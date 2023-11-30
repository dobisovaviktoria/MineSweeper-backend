package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBOperations {
    public static void insertPlayer(Player player){
        try (Connection connection = DatabaseConnection.getConnection()){
            String sql = "INSERT INTO INT_leaderboard( player_name, score, minesweeper_board_dimension) " +
                    "Values (?,?,?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
                // Set parameters for query
                preparedStatement.setString(1, player.getName());
                preparedStatement.setInt(2, player.getScore());
                preparedStatement.setString(3, player.getBoard_dimension());

                //Execute the query
                preparedStatement.executeUpdate();
                System.out.println("Player inserted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Player> getHighPlayersScores() {
        try(Connection connection = DatabaseConnection.getConnection()){
            Statement stmt = connection.createStatement();
            String query = "select " +
                    "initCap(player_name) as player_name, " +
                    "score, " +
                    "to_char(score_time,'yyyy/mm/dd HH:MI:SS') as score_time, " +
                    "coalesce(minesweeper_board_dimension,'') as board_dimension " +
                    "from INT_leaderboard " +
                    "order by score desc, score_time desc " +
                    "fetch first 5 rows with ties";
            try (ResultSet resultSet = stmt.executeQuery(query)){
                ArrayList<Player> players = new ArrayList<>();
//                System.out.printf("%-15s | %-6s | %-20s | %-6s\n","Name", "Score", "Time");
                while (resultSet.next()){
                    Player player = new Player(
                            resultSet.getString("player_name"),
                            resultSet.getInt("score"),
                            resultSet.getString("score_time"),
                            resultSet.getString("board_dimension")
                    );
                    players.add(player);
//                    System.out.printf( "%-15s | %-6s | %-15s\n",
//                           resultSet.getString("player_name"),
//                             resultSet.getString("score"),
//                            resultSet.getString("score_time"));
                }
                return players;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<Player>();
        }
    }



    public  static ArrayList<Player> SearchPlayerScore(String search) {
        System.out.println("Hey");
        try(Connection connection = DatabaseConnection.getConnection()){
            Statement stmt = connection.createStatement();
            String sql = "select " +
                    "initCap(player_name) as player_name, " +
                    "score, " +
                    "to_char(score_time,'yyyy/mm/dd HH:MI:SS') as score_time, " +
                    "coalesce(minesweeper_board_dimension,'') as board_dimension " +
                    "from INT_leaderboard "+
                    "where player_name = ? " +
                    "order by score desc, score_time desc " +
                    "fetch first 5 rows  with ties";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
                ArrayList<Player> players = new ArrayList<>();
                preparedStatement.setString(1, search);
                ResultSet resultSet = preparedStatement.executeQuery();
//                System.out.printf("%-15s | %-6s | %-20s\n","Name", "Score", "Time");
                while (resultSet.next()){
                    Player player = new Player(
                            resultSet.getString("player_name"),
                            resultSet.getInt("score"),
                            resultSet.getString("score_time"),
                            resultSet.getString("board_dimension")
                            );
                    players.add(player);
                }
                return players;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<Player>();
        }
    }

    public static void showPlayerPersonalScore(Player player) {
        try(Connection connection = DatabaseConnection.getConnection()){
            Statement stmt = connection.createStatement();
            String sql = "select " +
                    "initCap(player_name) as player_name, " +
                    "score, " +
                    "to_char(score_time,'yyyy/mm/dd HH:MI:SS') as score_time, " +
                    "coalesce(minesweeper_board_dimension,'') as board_dimension " +
                    "from INT_leaderboard "+
                    "where player_name = ? " +
                    "order by score desc, score_time desc " +
                    "fetch first 5 rows  with ties";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){
                preparedStatement.setString(1, player.getName());
                ResultSet resultSet = preparedStatement.executeQuery();
                System.out.printf("%-15s | %-6s | %-20s\n","Name", "Score", "Time");
                while (resultSet.next()){
                    System.out.printf( "%-15s | %-6s | %-20s\n",
                            resultSet.getString("player_name"),
                            resultSet.getString("score"),
                            resultSet.getString("score_time"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
//        Player newPlayer = new Player("Natsu",10, "180");
//        DBOperations.insertPlayer(newPlayer);
//        DBOperations.showHighScores();
//        DBOperations.SearchPlayerScore("Natstu");
//        DBOperations.showPlayerPersonalScore(newPlayer);
//        System.out.println(newPlayer.getName());
    }
}
