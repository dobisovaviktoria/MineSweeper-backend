package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * java connection to database.
 */
public class DatabaseConnection { public static void main(String[] args) {
        // JDBC URL, username, and password of PostgreSQL server
        String url = "jdbc:postgresql://localhost:5432/ascii01";
        String user = "postgres";
        String password = "Student_1234";

        // Load PostgreSQL JDBC Driver
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        // Establish a connection
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            if (connection != null) {
                System.out.println("Connected to the PostgreSQL server successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
