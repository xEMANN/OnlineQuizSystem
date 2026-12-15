
package com.onlinequizsystem.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Singleton Pattern:
    // A private static variable that stores the single instance
    // of the DatabaseConnection class.
    private static DatabaseConnection instance;

    // Stores the database connection.
    private Connection connection;

    // Singleton Pattern:
    // The constructor is private to prevent other classes
    // from creating objects using the new keyword.
    private DatabaseConnection() {
        try {
            String url = "jdbc:sqlite:C:/Users/ECC/Documents/NetBeansProjects/OnlineQuizSystem/OnlineQuizSystem.db";

            // Establishes the connection to the SQLite database.
            connection = DriverManager.getConnection(url);

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }

    // Singleton Pattern:
    // This public static method provides global access
    // to the single instance.
    // If the instance does not exist, it creates it.
    // Otherwise, it returns the existing instance.
    public static DatabaseConnection getInstance() {

        if (instance == null) {
            instance = new DatabaseConnection();
        }

        return instance;
    }

    // Returns the existing database connection
    // so other classes can execute SQL queries.
    public Connection getConnection() {
        return connection;
    }
}
