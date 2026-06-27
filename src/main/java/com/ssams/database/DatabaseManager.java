package com.ssams.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    // Database Information
    private static final String URL =
            "jdbc:mysql://localhost:6630/ssams";

    private static final String USER = "root";

    // Change this to your MySQL password
    private static final String PASSWORD = "Oumar2026?";

    /**
     * Returns a database connection
     */
    public static Connection getConnection() {

        Connection connection = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database Connected Successfully.");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL Driver Not Found.");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed.");
            e.printStackTrace();

        }

        return connection;
    }

    /**
     * Close database connection
     */
    public static void closeConnection(Connection connection) {

        try {

            if (connection != null) {

                connection.close();
                System.out.println("Database Connection Closed.");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }
}