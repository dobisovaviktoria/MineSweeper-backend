package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBOperations {
    public static void insertPlayer(IntPlayer intPlayer) {
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_player (first_name, last_name) " +
                    "values (?, ?) returning *; ";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Set parameters for query
                preparedStatement.setString(1, intPlayer.getFirstName());
                preparedStatement.setString(2, intPlayer.getLastName());

                //Execute the query
                preparedStatement.executeUpdate();
                resultSet = preparedStatement.getGeneratedKeys();
                System.out.println("IntPlayer inserted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insertBoard(IntBoard intBoard, IntPlayer intPlayer) {
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_board (player_id, row_count, column_count, score, level) " +
                    "values (?, ?, ?, ?, ?) returning *; ";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Set parameters for query
                preparedStatement.setInt(1, intPlayer.getId());
                preparedStatement.setInt(2, intBoard.getRowCount());
                preparedStatement.setInt(3, intBoard.getColumnCount());
                preparedStatement.setInt(4, intBoard.getScore());
                preparedStatement.setString(5, intBoard.getLevel());

                //Execute the query
                preparedStatement.executeUpdate();
                resultSet = preparedStatement.getGeneratedKeys();
                System.out.println("IntPlayer inserted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insertDuration(IntGameDuration intGameDuration) {
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_game_duration (board_id, duration) " +
                    "values (?, ?) returning *; ";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Set parameters for query
                preparedStatement.setInt(1, intGameDuration.getBoard_id());
                preparedStatement.setFloat(2, intGameDuration.getDuration());

                //Execute the query
                preparedStatement.executeUpdate();
                resultSet = preparedStatement.getGeneratedKeys();
                System.out.println("IntPlayer inserted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insertSquare(IntSquare intSquare) {
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_square (board_id, row_number, column_number, cell_content) " +
                    "values (?, ?, ?, ?) returning *; ";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Set parameters for query
                preparedStatement.setInt(1, intSquare.getBoardId());
                preparedStatement.setInt(2, intSquare.getRowNumber());
                preparedStatement.setInt(2, intSquare.getColumnNumber());
                preparedStatement.setString(2, intSquare.getCellContent());

                //Execute the query
                preparedStatement.executeUpdate();
                resultSet = preparedStatement.getGeneratedKeys();
                System.out.println("IntPlayer inserted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<IntPlayer> getHighPlayersScores() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DatabaseConnection.getConnection();
            Statement stmt = connection.createStatement();
            String query = "select ip.id, " +
                    "initcap(ip.first_name) as first_name, " +
                    "initcap(ip.last_name) as last_name, " +
                    "ib.row_count, " +
                    "ib.column_count, " +
                    "ib.score, " +
                    "ib.level, " +
                    "igd.board_id, " +
                    "igd.duration, " +
                    "to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') as board_created_at " +
                    "from int_player ip " +
                    "join int_board ib on ip.id = ib.player_id " +
                    "JOIN int_game_duration igd on ib.id = igd.board_id " +
                    "order by ib.score desc, ib.created_at desc " +
                    "FETCH FIRST 5 ROWS " +
                    "WITH TIES; ";
            resultSet = stmt.executeQuery(query);
            ArrayList<IntPlayer> intPlayers = new ArrayList<>();
//                System.out.printf("%-15s | %-6s | %-20s | %-6s\n","Name", "Score", "Time");
            while (resultSet.next()) {
                IntPlayer intPlayer = new IntPlayer(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name")
                );
                IntGameDuration intGameDuration = new IntGameDuration(
                        resultSet.getInt("id"),
                        resultSet.getInt("board_id"),
                        resultSet.getFloat("duration")
                );
                IntBoard intBoard = new IntBoard(
                        resultSet.getInt("id"),
                        resultSet.getInt("row_count"),
                        resultSet.getInt("column_count"),
                        resultSet.getInt("score"),
                        resultSet.getString("level"),
                        resultSet.getString("board_created_at")
                );
                intBoard.setIntGameDuration(intGameDuration);
                intPlayer.setIntBoard(intBoard);
                intPlayers.add(intPlayer);
                System.out.printf("%-15s | %-6s | %-15s\n",
                        resultSet.getString("column_count"),
                        resultSet.getString("first_name"),
                        resultSet.getString("board_created_at"));
            }
            return intPlayers;
    } catch(
    SQLException e)

    {
        e.printStackTrace();
        return new ArrayList<IntPlayer>();
    }
        finally

    {
        closeConnection(connection);
        closePrepareStatement(preparedStatement);
        closeResultSet(resultSet);
    }

}

    public static ArrayList<IntPlayer> searchPlayerScore(String searchInput) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "select ip.id, " +
                    "       initcap(ip.first_name) as first_name, " +
                    "       initcap(ip.last_name) as last_name, " +
                    "       ib.row_count, " +
                    "       ib.column_count, " +
                    "       ib.score, " +
                    "       ib.level, " +
                    "       igd.board_id, " +
                    "       igd.duration, " +
                    "       to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') as board_created_at " +
                    "from int_player ip " +
                    "         join int_board ib on ip.id = ib.player_id " +
                    "         join int_game_duration igd on ib.id = igd.board_id " +
                    "where lower(concat(first_name, ' ', last_name)) like concat(lower(?), '%') " +
                    "order by ib.score desc, ib.created_at desc; ";
                preparedStatement = connection.prepareStatement(sql);
                ArrayList<IntPlayer> intPlayers = new ArrayList<>();
                preparedStatement.setString(1, searchInput);
                resultSet = preparedStatement.executeQuery();
//                System.out.printf("%-15s | %-6s | %-20s\n","Name", "Score", "Time");
                while (resultSet.next()) {
                    IntPlayer intPlayer = new IntPlayer(
                            resultSet.getInt("id"),
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name")
                    );
                    IntGameDuration intGameDuration = new IntGameDuration(
                            resultSet.getInt("id"),
                            resultSet.getInt("board_id"),
                            resultSet.getFloat("duration")
                    );
                    IntBoard intBoard = new IntBoard(
                            resultSet.getInt("id"),
                            resultSet.getInt("row_count"),
                            resultSet.getInt("column_count"),
                            resultSet.getInt("score"),
                            resultSet.getString("level"),
                            resultSet.getString("board_created_at")
                    );
                    intBoard.setIntGameDuration(intGameDuration);
                    intPlayer.setIntBoard(intBoard);
                    intPlayers.add(intPlayer);
                    System.out.printf( "%-15s | %-6s | %-15s\n",
                            resultSet.getString("column_count"),
                            resultSet.getString("first_name"),
                            resultSet.getString("board_created_at"));
                }
                return intPlayers;
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<IntPlayer>();
        }
        finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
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
        searchPlayerScore("intplayer");
    }
}
