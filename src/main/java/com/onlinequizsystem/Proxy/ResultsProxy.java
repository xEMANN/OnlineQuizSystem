
package com.onlinequizsystem.Proxy;

import com.onlinequizsystem.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ResultsProxy implements ResultsAccess {

    private final RealResultsAccess realAccess;

    public ResultsProxy() {
        realAccess = new RealResultsAccess();
    }

    @Override
    public List<StudentResult> getResults(
            int teacherId, int quizId, int studentId) throws SQLException {

        if (teacherId <= 0) {
            throw new SecurityException("Invalid teacher ID.");
        }

        if (quizId <= 0) {
            throw new IllegalArgumentException("Invalid quiz ID.");
        }

        if (studentId < 0) {
            throw new IllegalArgumentException("Invalid student ID.");
        }

        String sql =
            "SELECT 1 " +
            "FROM Quizzes q " +
            "JOIN Courses c ON q.Course_id = c.Course_id " +
            "JOIN Users u ON u.User_id = c.Teacher_id " +
            "WHERE q.Quiz_id = ? " +
            "AND c.Teacher_id = ? " +
            "AND LOWER(TRIM(u.Role)) = 'teacher'";

        Connection con =
            DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, quizId);
            pst.setInt(2, teacherId);

            try (ResultSet rs = pst.executeQuery()) {

                if (!rs.next()) {
                    throw new SecurityException(
                        "You are not allowed to view this quiz results."
                    );
                }
            }
        }

        return realAccess.getResults(teacherId, quizId, studentId);
    }
}
