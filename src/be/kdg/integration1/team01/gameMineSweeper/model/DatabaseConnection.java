package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * java connection to database.
 */
public class DatabaseConnection {
        // JDBC URL, username, and password of PostgreSQL server
       private static final String url = "jdbc:postgresql://localhost:5432/ascii01";
       private static final String user = "postgres";
       private static final String password = "Student_1234";

        // Load PostgreSQL JDBC Driver
       static {
           try {
                Class.forName("org.postgresql.Driver");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
    }
        // Establish a connection
        public static Connection getConnection() throws SQLException{
            return DriverManager.getConnection(url,user,password);
        }
    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            if (connection != null) {
                System.out.println("Connected to the PostgreSQL server successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
