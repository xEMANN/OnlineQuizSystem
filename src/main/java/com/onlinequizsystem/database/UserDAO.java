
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
}
