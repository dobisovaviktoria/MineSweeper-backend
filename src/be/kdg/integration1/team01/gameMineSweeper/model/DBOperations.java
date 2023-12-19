package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBOperations {

    public static IntPlayer verifyPlayer(int playerId, String firstName) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        IntPlayer selectedPlayer = null;
        try {
            // Create connection and execute query
            connection = DatabaseConnection.getConnection();
            String sql = "select * from int_player " +
                    "where id = ? and lower(first_name) = lower(?); ";
            preparedStatement = connection.prepareStatement(sql);

            // Set parameters for query
            preparedStatement.setInt(1, playerId);
            preparedStatement.setString(2, firstName);

            //Execute the query
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                selectedPlayer = new IntPlayer(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name")
                );
                return selectedPlayer;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static IntPlayer insertPlayer(String firstName, String lastName) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        IntPlayer insertedPlayer = null;
        try {
            // Create connection and execute query
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_player (first_name, last_name) " +
                    "values (?, ?) returning *; ";
            preparedStatement = connection.prepareStatement(sql);

            // Set parameters for query
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);

            //Execute the query
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                insertedPlayer = new IntPlayer(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name")
                );
                return insertedPlayer;
            }
            return null;
        } catch (SQLException e) {
//            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static IntBoard insertBoard(IntBoard intBoard) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        IntBoard insertedBoard = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_board (player_id, row_count, column_count, score, level) " +
                    "values (?, ?, ?, ?, ?) returning *; ";

            preparedStatement = connection.prepareStatement(sql);
            // Set parameters for query
            preparedStatement.setInt(1, intBoard.getPlayerId());
            preparedStatement.setInt(2, intBoard.getRowCount());
            preparedStatement.setInt(3, intBoard.getColumnCount());
            preparedStatement.setInt(4, intBoard.getScore());
            preparedStatement.setString(5, intBoard.getLevel());

            //Execute the query
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                insertedBoard = new IntBoard(
                        resultSet.getInt("id"),
                        resultSet.getInt("player_id"),
                        resultSet.getInt("row_count"),
                        resultSet.getInt("column_count"),
                        resultSet.getInt("score"),
                        resultSet.getString("level")
                );
                return insertedBoard;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static void updateBoardScore(IntBoard intBoard) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "update int_board set score = ? " +
                    "where id = ? ; ";

            preparedStatement = connection.prepareStatement(sql);
            // Set parameters for query
            preparedStatement.setInt(1, intBoard.getScore());
            preparedStatement.setInt(2, intBoard.getId());

            //Execute the query
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
        }
    }

    public static IntGameDuration insertDuration(IntGameDuration intGameDuration) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        IntGameDuration insertedIntGameDuration = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_game_duration (board_id, duration) " +
                    "values (?, ?) returning *; ";
            preparedStatement = connection.prepareStatement(sql);
            // Set parameters for query
            preparedStatement.setInt(1, intGameDuration.getBoardId());
            preparedStatement.setFloat(2, intGameDuration.getDuration());

            //Execute the query
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                insertedIntGameDuration = new IntGameDuration(
                        resultSet.getInt("id"),
                        resultSet.getInt("board_id"),
                        resultSet.getFloat("duration")
                );
                return insertedIntGameDuration;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static void insertSquares(int boardId, ArrayList<IntSquare> intSquares) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "insert into int_square (board_id, row_number, column_number, cell_content, is_revealed) " +
                    "values (?, ?, ?, ?, ?);";
            preparedStatement = connection.prepareStatement(sql);
            int count = 0;

            for (IntSquare square : intSquares) {
                // Set parameters for query
                preparedStatement.setInt(1, boardId);
                preparedStatement.setInt(2, square.getRowNumber());
                preparedStatement.setInt(3, square.getColumnNumber());
                preparedStatement.setString(4, square.getCellContent());
                preparedStatement.setBoolean(5, square.isRevealed());

                preparedStatement.addBatch();
                count++;
                // execute every 100 rows or less
                if (count % 100 == 0 || count == intSquares.size()) {
                    preparedStatement.executeBatch();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
        }
    }

    public static void deleteSquares(int boardId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "delete from int_square " +
                    "where board_id = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, boardId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
        }
    }

    public static ArrayList<IntPlayer> getHighPlayersScores() {
        Connection connection = null;
        ResultSet resultSet = null;
        Statement statement = null;
        try {
            connection = DatabaseConnection.getConnection();
            statement = connection.createStatement();
            String query = "select ip.id                                  as player_id, " +
                    "       initcap(ip.first_name)                        as first_name, " +
                    "       initcap(ip.last_name)                         as last_name, " +
                    "       ib.row_count, " +
                    "       ib.column_count, " +
                    "       ib.score, " +
                    "       ib.level, " +
                    "       gd.board_id, " +
                    "       sum(gd.duration)                                game_duration, " +
                    "       to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') as board_created_at " +
                    "from int_player ip " +
                    "         join int_board ib on ip.id = ib.player_id " +
                    "         join int_game_duration gd on ib.id = gd.board_id " +
                    "group by ip.id, initcap(ip.first_name), initcap(ip.last_name), ib.row_count, " +
                    "ib.column_count, ib.score, ib.level, gd.board_id, " +
                    "to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') " +
                    "order by ib.score desc, board_created_at desc " +
                    "    FETCH FIRST 5 ROWS " +
                    "WITH TIES; ";

            resultSet = statement.executeQuery(query);
            ArrayList<IntPlayer> intPlayers = new ArrayList<>();

            while (resultSet.next()) {
                IntPlayer intPlayer = new IntPlayer(
                        resultSet.getInt("player_id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name")
                );
                IntGameDuration intGameDuration = new IntGameDuration(
                        resultSet.getInt("board_id"),
                        resultSet.getFloat("game_duration")
                );
                IntBoard intBoard = new IntBoard(
                        resultSet.getInt("board_id"),
                        resultSet.getInt("player_id"),
                        resultSet.getInt("row_count"),
                        resultSet.getInt("column_count"),
                        resultSet.getInt("score"),
                        resultSet.getString("level"),
                        resultSet.getString("board_created_at")
                );
                intBoard.setIntGameDuration(intGameDuration);
                intPlayer.setIntBoard(intBoard);
                intPlayers.add(intPlayer);
            }
            if (!intPlayers.isEmpty())
                return intPlayers;
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closeResultSet(resultSet);
            closeStatement(statement);
        }
    }

    public static ArrayList<IntPlayer> getAllPlayers() {
        Connection connection = null;
        ResultSet resultSet = null;
        Statement statement = null;
        IntPlayer intPlayer = null;
        try {
            connection = DatabaseConnection.getConnection();
            statement = connection.createStatement();
            String query = "select * " +
                    "from int_player " +
                    "order by id; ";

            resultSet = statement.executeQuery(query);
            ArrayList<IntPlayer> intPlayers = new ArrayList<>();

            while (resultSet.next()) {
                intPlayer = new IntPlayer(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name")
                );
                intPlayers.add(intPlayer);
            }

            if (!intPlayers.isEmpty())
                return intPlayers;
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closeResultSet(resultSet);
            closeStatement(statement);
        }
    }

    public static ArrayList<IntPlayer> searchPlayerScore(String searchInput) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        ArrayList<IntPlayer> intPlayers = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "select ip.id, " +
                    "       initcap(ip.first_name) as first_name, " +
                    "       initcap(ip.last_name) as last_name, " +
                    "       ib.player_id, " +
                    "       ib.row_count, " +
                    "       ib.column_count, " +
                    "       ib.score, " +
                    "       ib.level, " +
                    "       gd.board_id, " +
                    "       gd.duration, " +
                    "       to_char(ib.created_at, 'yyyy/mm/dd HH:MI:SS') as board_created_at " +
                    "from int_player ip " +
                    "         join int_board ib on ip.id = ib.player_id " +
                    "         join int_game_duration gd on ib.id = gd.board_id " +
                    "where lower(concat(first_name, ' ', last_name)) like concat(lower(?), '%') " +
                    "order by ib.score desc, ib.created_at desc; ";

            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, searchInput);
            resultSet = preparedStatement.executeQuery();
            intPlayers = new ArrayList<>();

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
                        resultSet.getInt("player_id"),
                        resultSet.getInt("row_count"),
                        resultSet.getInt("column_count"),
                        resultSet.getInt("score"),
                        resultSet.getString("level"),
                        resultSet.getString("board_created_at")
                );
                intBoard.setIntGameDuration(intGameDuration);
                intPlayer.setIntBoard(intBoard);
                intPlayers.add(intPlayer);
            }
            if (!intPlayers.isEmpty())
                return intPlayers;
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static IntBoard retrieveBoard(int playerID) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        IntBoard intBoard = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "select id, " +
                    "       player_id, " +
                    "       row_count, " +
                    "       column_count, " +
                    "       score, " +
                    "       level, " +
                    "       created_at " +
                    "from int_board " +
                    "where player_id = ? " +
                    "order by created_at desc " +
                    "limit 1;";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, playerID);
            resultSet = preparedStatement.executeQuery();
            intBoard = new IntBoard();
//                System.out.printf("%-15s | %-6s | %-20s\n","Name", "Score", "Time");
            if (resultSet.next()) {
                intBoard.setId(resultSet.getInt("id"));
                intBoard.setPlayerId(resultSet.getInt("player_id"));
                intBoard.setRowCount(resultSet.getInt("row_count"));
                intBoard.setColumnCount(resultSet.getInt("column_count"));
                intBoard.setScore(resultSet.getInt("score"));
                intBoard.setLevel(resultSet.getString("level"));
                intBoard.setCreatedAt(resultSet.getString("created_at"));
                return intBoard;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static ArrayList<IntSquare> retrieveSquares(int boardId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        ArrayList<IntSquare> squares = null;
        IntSquare intSquare = null;
        try {
            connection = DatabaseConnection.getConnection();
            String sql = "select board_id, " +
                    "       id as square_id, " +
                    "       row_number, " +
                    "       column_number, " +
                    "       cell_content, " +
                    "       is_revealed, " +
                    "       is_flagged " +
                    "from int_square " +
                    "where board_id = ?;";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, boardId);
            resultSet = preparedStatement.executeQuery();
            squares = new ArrayList<IntSquare>();
//                System.out.printf("%-15s | %-6s | %-20s\n","Name", "Score", "Time");
            while (resultSet.next()) {
                intSquare = new IntSquare();
                intSquare.setBoardId(resultSet.getInt("board_id"));
                intSquare.setId(resultSet.getInt("square_id"));
                intSquare.setRowNumber(resultSet.getInt("row_number"));
                intSquare.setColumnNumber(resultSet.getInt("column_number"));
                intSquare.setCellContent(resultSet.getString("cell_content"));
                intSquare.setRevealed(resultSet.getBoolean("is_revealed"));
                intSquare.setFlagged(resultSet.getBoolean("is_flagged"));
                squares.add(intSquare);
            }
            if (!squares.isEmpty())
                return squares;
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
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
                    "    cell_content  varchar(5), " +
                    "    is_revealed   boolean default false, " +
                    "    is_flagged    boolean default false " +
                    "); ";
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
        retrieveBoard(1);
    }
}
