package com.onlinequizsystem;
import com.onlinequizsystem.database.DatabaseConnection;
public class Main {

    public static void main(String[] args) {
        DatabaseConnection.getInstance().getConnection();
    }
}
