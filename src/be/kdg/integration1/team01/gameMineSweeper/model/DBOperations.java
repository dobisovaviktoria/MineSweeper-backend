package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBOperations {
    public static void insertPlayer(IntPlayer intPlayer) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO INT_leaderboard( player_name, score, minesweeper_board_dimension) " +
                    "Values (?,?,?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Set parameters for query
//                preparedStatement.setString(1, intPlayer.getName());
//                preparedStatement.setInt(2, intPlayer.getScore());
//                preparedStatement.setString(3, intPlayer.getBoard_dimension());

                //Execute the query
                preparedStatement.executeUpdate();
                System.out.println("IntPlayer inserted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<IntPlayer> getHighPlayersScores() {
        try (Connection connection = DatabaseConnection.getConnection()) {
            Statement stmt = connection.createStatement();
            String query = "select " +
                    "initCap(player_name) as player_name, " +
                    "score, " +
                    "to_char(score_time,'yyyy/mm/dd HH:MI:SS') as score_time, " +
                    "coalesce(minesweeper_board_dimension,'') as board_dimension " +
                    "from INT_leaderboard " +
                    "order by score desc, score_time desc " +
                    "fetch first 5 rows with ties";
            try (ResultSet resultSet = stmt.executeQuery(query)) {
                ArrayList<IntPlayer> intPlayers = new ArrayList<>();
//                System.out.printf("%-15s | %-6s | %-20s | %-6s\n","Name", "Score", "Time");
                while (resultSet.next()) {
//                    IntPlayer intPlayer = new IntPlayer(
//                            resultSet.getString("player_name"),
//                            resultSet.getInt("score"),
//                            resultSet.getString("score_time"),
//                            resultSet.getString("board_dimension")
//                    );
//                    intPlayers.add(intPlayer);
//                    System.out.printf( "%-15s | %-6s | %-15s\n",
//                           resultSet.getString("player_name"),
//                             resultSet.getString("score"),
//                            resultSet.getString("score_time"));
                }
                return intPlayers;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<IntPlayer>();
        }
    }


    public static ArrayList<IntPlayer> SearchPlayerScore(String search) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String sql = "select " +
                    "initCap(player_name) as player_name, " +
                    "score, " +
                    "to_char(score_time,'yyyy/mm/dd HH:MI:SS') as score_time, " +
                    "coalesce(minesweeper_board_dimension,'') as board_dimension " +
                    "from INT_leaderboard " +
                    "where lower(player_name) = ? " +
                    "order by score desc, score_time desc " +
                    "fetch first 5 rows  with ties";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                ArrayList<IntPlayer> intPlayers = new ArrayList<>();
                preparedStatement.setString(1, search.toLowerCase());
                ResultSet resultSet = preparedStatement.executeQuery();
//                System.out.printf("%-15s | %-6s | %-20s\n","Name", "Score", "Time");
                while (resultSet.next()) {
//                    IntPlayer intPlayer = new IntPlayer(
//                            resultSet.getString("player_name"),
//                            resultSet.getInt("score"),
//                            resultSet.getString("score_time"),
//                            resultSet.getString("board_dimension")
//                    );
//                    intPlayers.add(intPlayer);
                }
                return intPlayers;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<IntPlayer>();
        }
    }

    public static void showPlayerPersonalScore(IntPlayer intPlayer) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            Statement stmt = connection.createStatement();
            String sql = "select " +
                    "initCap(player_name) as player_name, " +
                    "score, " +
                    "to_char(score_time,'yyyy/mm/dd HH:MI:SS') as score_time, " +
                    "coalesce(minesweeper_board_dimension,'') as board_dimension " +
                    "from INT_leaderboard " +
                    "where player_name = ? " +
                    "order by score desc, score_time desc " +
                    "fetch first 5 rows  with ties";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
//                preparedStatement.setString(1, intPlayer.getName());
                ResultSet resultSet = preparedStatement.executeQuery();
                System.out.printf("%-15s | %-6s | %-20s\n", "Name", "Score", "Time");
                while (resultSet.next()) {
                    System.out.printf("%-15s | %-6s | %-20s\n",
                            resultSet.getString("player_name"),
                            resultSet.getString("score"),
                            resultSet.getString("score_time"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void configDatabase() {
        createDatabase();
        createIntPlayerTable();
        createIntBoardTable();
        createIntGameDurationTable();
        createIntSquareTable();
    }

    private static void createDatabase() {
        Connection conn = null;
        Statement statement = null;
        try {
            conn = DatabaseConnection.getConnection();
            String createSql = "CREATE DATABASE ascii01";
            statement = conn.createStatement();
            statement.executeUpdate(createSql);

        } catch (Exception ex) {
//            System.err.println(ex);
        } finally {
            closeStatement(statement);
            closeConnection(conn);
        }
    }

    private static void createIntPlayerTable() {
        Connection conn = null;
        Statement statement = null;
        try {
            conn = DatabaseConnection.getConnection();
            String createSql = "CREATE TABLE IF NOT EXISTS int_player " +
                    "( " +
                    "    id         serial PRIMARY KEY, " +
                    "    first_name varchar(100) NOT NULL, " +
                    "    last_name  varchar(100) NOT NULL, " +
                    "    created_at  timestamp default current_timestamp, " +
                    "    UNIQUE (first_name, last_name) " +
                    ");";
            statement = conn.createStatement();
            statement.executeUpdate(createSql);

        } catch (Exception ex) {
            System.err.println(ex);
        } finally {
            closeStatement(statement);
            closeConnection(conn);
        }
    }

    private static void createIntBoardTable() {
        Connection conn = null;
        Statement statement = null;
        try {
            conn = DatabaseConnection.getConnection();
            String createSql = "CREATE TABLE IF NOT EXISTS int_board " +
                    "( " +
                    "    id           serial PRIMARY KEY, " +
                    "    player_id    int " +
                    "        CONSTRAINT fk_player_id REFERENCES int_player (id), " +
                    "    row_count    int NOT NULL, " +
                    "    column_count int NOT NULL, " +
                    "    score        int       default 0, " +
                    "    level        char(1)   default '1' " +
                    "        CONSTRAINT ck_level check (level in ('1', '2', '3')), " +
                    "    created_at    timestamp default current_timestamp " +
                    ");";
            statement = conn.createStatement();
            statement.executeUpdate(createSql);

        } catch (Exception ex) {
            System.err.println(ex);
        } finally {
            closeStatement(statement);
            closeConnection(conn);
        }
    }

    private static void createIntGameDurationTable() {
        Connection conn = null;
        Statement statement = null;
        try {
            conn = DatabaseConnection.getConnection();
            String createSql = "CREATE TABLE IF NOT EXISTS int_game_duration " +
                    "( " +
                    "    id       serial PRIMARY KEY, " +
                    "    board_id int " +
                    "        CONSTRAINT fk_board_id REFERENCES int_board (id), " +
                    "    duration numeric NOT NULL " +
                    ");";
            statement = conn.createStatement();
            statement.executeUpdate(createSql);

        } catch (Exception ex) {
            System.err.println(ex);
        } finally {
            closeStatement(statement);
            closeConnection(conn);
        }
    }

    private static void createIntSquareTable() {
        Connection conn = null;
        Statement statement = null;
        try {
            conn = DatabaseConnection.getConnection();
            String createSql = "CREATE TABLE IF NOT EXISTS int_square " +
                    "( " +
                    "    id            serial PRIMARY KEY, " +
                    "    board_id      int " +
                    "        CONSTRAINT fk_board_id REFERENCES int_board (id), " +
                    "    row_number    int NOT NULL, " +
                    "    column_number int NOT NULL, " +
                    "    cell_content  char(5) " +
                    ");";
            statement = conn.createStatement();
            statement.executeUpdate(createSql);

        } catch (Exception ex) {
            System.err.println(ex);
        } finally {
            closeStatement(statement);
            closeConnection(conn);
        }
    }

    private static void closeConnection(Connection conn) {
        try {
            if (conn != null)
                conn.close();
        } catch (Exception ex) {

        }
    }

    private static void closeStatement(Statement statement) {
        try {
            if (statement != null)
                statement.close();
        } catch (Exception ex) {

        }
    }

    private static void closePrepareStatement(PreparedStatement preparedStatement) {
        try {
            if (preparedStatement != null)
                preparedStatement.close();
        } catch (Exception ex) {

        }
    }

    private static void closeResultSet(ResultSet resultSet) {
        try {
            if (resultSet != null)
                resultSet.close();
        } catch (Exception ex) {

        }
    }

    public static void main(String[] args) {
        configDatabase();
    }
}
