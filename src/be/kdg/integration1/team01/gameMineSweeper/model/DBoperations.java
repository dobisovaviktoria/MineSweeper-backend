package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.*;

public class DBoperations {
    public static void insertPlayer(Player player){
        try (Connection connection = DatabaseConnection.getConnection()){
            String sql = "INSERT INTO INT_leaderboard( player_name, score) Values (?,?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
                // Set parameters for query
                preparedStatement.setString(1, player.getName());
                preparedStatement.setInt(2, player.getScore());

                //Execute the query
                preparedStatement.executeUpdate();
                System.out.println("Player inserted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static void showHighScores() {
        try(Connection connection = DatabaseConnection.getConnection()){
            Statement stmt = connection.createStatement();
            String sql = "select player_name, score, score_time from INT_leaderboard order by score desc fetch first 5 rows  with ties";
            try (ResultSet resultSet = stmt.executeQuery(sql)){
                System.out.printf("%-15s | %-6s | %-15s\n","Name", "Score", "Time");
                while (resultSet.next()){
                    System.out.printf( "%-15s | %-6s | %-15s\n",
                           resultSet.getString("player_name"),
                             resultSet.getString("score"),  resultSet.getString("score_time"));

                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void showPlayerPersonalScore(Player player) {
        try(Connection connection = DatabaseConnection.getConnection()){
            Statement stmt = connection.createStatement();
            String sql = "select player_name, score, score_time from INT_leaderboard " +
                    "where player_name = ? " +
                    "order by score desc fetch first 5 rows  with ties";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
                preparedStatement.setString(1, player.getName());
                ResultSet resultSet = preparedStatement.executeQuery();
                System.out.printf("%-15s | %-6s | %-15s\n","Name", "Score", "Time");
                while (resultSet.next()){
                    System.out.printf( "%-15s | %-6s | %-15s\n",
                            resultSet.getString("player_name"),
                            resultSet.getString("score"),  resultSet.getString("score_time"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        Player newPlayer = new Player(null,"Eren Yeager", 180);
//        DBoperations.insertPlayer(newPlayer);
//        DBoperations.showHighScores();
        DBoperations.showPlayerPersonalScore(newPlayer);
//        System.out.println(newPlayer.getName());
    }
}
