
package com.onlinequizsystem.Proxy;

import com.onlinequizsystem.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ResultsProxy implements ResultsAccess {

    private RealResultsAccess realAccess;

    public ResultsProxy() {
        realAccess = new RealResultsAccess();
    }

    // Proxy checks whether the user is an authorized teacher.
    @Override
    public List<StudentResult> getResults(int teacherId, String studentName)
            throws SQLException {

        if (teacherId <= 0) {
            throw new SecurityException("Invalid teacher ID.");
        }

        String sql =
            "SELECT 1 FROM Users " +
            "WHERE User_id = ? " +
            "AND LOWER(TRIM(Role)) = 'teacher'";

        Connection con = DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, teacherId);

            try (ResultSet rs = pst.executeQuery()) {

                if (!rs.next()) {
                    throw new SecurityException(
                        "Access denied. Only teachers can view results."
                    );
                }
            }
        }

        // Access is allowed. Delegate the request to the real object.
        return realAccess.getResults(teacherId, studentName);
    }
}
