package com.onlinequizsystem.database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public boolean login(String email, String password, String role) {

        String sql = "SELECT * FROM Users "
                   + "WHERE TRIM(Email) = ? "
                   + "AND Password = ? "
                   + "AND TRIM(Role) = ?";

        try {
            Connection connection =
                    DatabaseConnection.getInstance().getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, email.trim());
            statement.setString(2, password.trim());
            statement.setString(3, role.trim());

            System.out.println("Email parameter: [" + email.trim() + "]");
            System.out.println("Password parameter length: " + password.length());
            System.out.println("Role parameter: [" + role.trim() + "]");

            ResultSet result = statement.executeQuery();

            boolean found = result.next();

            System.out.println("Login Result: " + found);

            result.close();
            statement.close();

            return found;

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
               + "WHERE TRIM(Email) = ? "
               + "AND Password = ? "
               + "AND TRIM(Role) = 'Teacher'";

    try {
        Connection connection =
                DatabaseConnection.getInstance().getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, email.trim());
        statement.setString(2, password.trim());

        ResultSet result = statement.executeQuery();

        if (result.next()) {
            int id = result.getInt("User_id");
            result.close();
            statement.close();
            return id;
        }

        result.close();
        statement.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return -1;
}

    
}
