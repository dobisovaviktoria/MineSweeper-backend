package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.*;

public class Select {
  public static void showHighScores() {
      try(Connection connection = DatabaseConnection.getConnection()){
          Statement stmt = connection.createStatement();
          String sql = "select player_name, score, score_time from INT_leaderboard order by score desc fetch first 5 rows  with ties ";
          try (ResultSet resultSet = stmt.executeQuery(sql)){
              while (resultSet.next()){
                  System.out.println("Name:" + resultSet.getString("player_name"));
                  System.out.println("Score:" + resultSet.getString("score"));
                  System.out.println("Time:" + resultSet.getString("score_time"));
              }
          }
      } catch (SQLException e) {
          e.printStackTrace();
      }
  }
}
