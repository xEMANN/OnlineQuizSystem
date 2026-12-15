
package com.onlinequizsystem.Proxy;

import com.onlinequizsystem.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RealResultsAccess implements ResultsAccess {

    @Override
    public List<StudentResult> getResults(int teacherId, String studentName)
            throws SQLException {

        List<StudentResult> results = new ArrayList<>();

        String sql =
            "SELECT u.Name AS StudentName, " +
            "r.Score, " +
            "CASE " +
            " WHEN COALESCE(SUM(qn.Marks), 0) > 0 " +
            " THEN (r.Score * 100.0 / SUM(qn.Marks)) " +
            " ELSE 0 " +
            "END AS Percentage, " +
            "r.Submission_date AS ResultDate " +
            "FROM Results r " +
            "JOIN Users u ON r.Student_id = u.User_id " +
            "JOIN Quizzes q ON r.Quiz_id = q.Quiz_id " +
            "JOIN Courses c ON q.Course_id = c.Course_id " +
            "LEFT JOIN Questions qn ON q.Quiz_id = qn.Quiz_id " +
            "WHERE c.Teacher_id = ? " +
            "AND LOWER(TRIM(u.Role)) = 'student' " +
            "AND LOWER(u.Name) LIKE LOWER(?) " +
            "GROUP BY r.Result_id, u.Name, r.Score, " +
            "r.Submission_date " +
            "ORDER BY r.Submission_date DESC";

        Connection con = DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, teacherId);

            String search = (studentName == null) ? "" : studentName.trim();
            pst.setString(2, "%" + search + "%");

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    StudentResult result = new StudentResult(
                        rs.getString("StudentName"),
                        rs.getDouble("Score"),
                        rs.getDouble("Percentage"),
                        rs.getString("ResultDate"),
                        "Submitted"
                    );

                    results.add(result);
                }
            }
        }

        return results;
    }
}
