package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert {
    public static void insertPlayer(Player player){
        try (Connection connection = DatabaseConnection.getConnection()){
            String sql = "INSERT INTO INT_leaderboard(id, player_name, score) Values (?,?)";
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
}