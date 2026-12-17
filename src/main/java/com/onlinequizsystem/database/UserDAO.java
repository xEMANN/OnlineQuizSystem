package com.onlinequizsystem.database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public boolean login(String email, String password, String role) {

    String sql = "SELECT 1 FROM Users "
               + "WHERE LOWER(TRIM(Email)) = LOWER(?) "
               + "AND Password = ? "
               + "AND LOWER(TRIM(Role)) = LOWER(?)";

    try {
        Connection connection =
                DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement statement =
                connection.prepareStatement(sql)) {

            statement.setString(1, email.trim());
            statement.setString(2, password);
            statement.setString(3, role.trim());

            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
    
public ResultSet getUser(String email, String password, String role)
        throws SQLException {

    String sql = "SELECT User_id, Name, Email FROM Users "
               + "WHERE TRIM(Email) = ? "
               + "AND Password = ? "
               + "AND TRIM(Role) = ?";

    Connection connection =
            DatabaseConnection.getInstance().getConnection();

    PreparedStatement statement =
            connection.prepareStatement(sql);

    statement.setString(1, email.trim());
    statement.setString(2, password.trim());
    statement.setString(3, role.trim());

    return statement.executeQuery();
}

public int getTeacherId(String email, String password) {

    String sql = "SELECT User_id FROM Users "
               + "WHERE LOWER(TRIM(Email)) = LOWER(?) "
               + "AND Password = ? "
               + "AND LOWER(TRIM(Role)) = 'teacher'";

    try {
        Connection connection =
                DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement statement =
                connection.prepareStatement(sql)) {

            statement.setString(1, email.trim());
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt("User_id");
                }
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return -1;
}

    
}
