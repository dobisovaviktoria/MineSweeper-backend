package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.Timestamp;
import java.util.ArrayList;

public class IntBoard {
    private int id = -1;
    private int playerId;
    private int rowCount;
    private int columnCount;
    private int score;
    private int revealedCellCount;
    private String level = "1";
    private boolean canPlay = true;
    private String createdAt;
    private IntGameDuration intGameDuration;
    private ArrayList<IntSquare> intSquares;

    public IntBoard() {
    }

    public IntBoard(int id, int playerId, int rowCount, int columnCount, int score, int revealedCellCount, String level, boolean canPlay, String createdAt) {
        this.id = id;
        this.playerId = playerId;
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.score = score;
        this.revealedCellCount = revealedCellCount;
        this.level = level;
        this.canPlay = canPlay;
        this.createdAt = createdAt;
    }

    public IntBoard(int id, int playerId, int rowCount, int columnCount, int score, String level, String createdAt) {
        this(id, playerId, rowCount, columnCount, score, 0, level, false, createdAt);
    }

    public IntBoard(int id, int playerId, int rowCount, int columnCount, int score, int revealedCellCount, String level, boolean canPlay) {
        this(id, playerId, rowCount, columnCount, score, revealedCellCount, level, canPlay, new Timestamp(System.currentTimeMillis()).toString());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public int getRowCount() {
        return rowCount;
    }

    public void setRowCount(int rowCount) {
        this.rowCount = rowCount;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public void setColumnCount(int columnCount) {
        this.columnCount = columnCount;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public void setIntGameDuration(IntGameDuration intGameDuration) {
        this.intGameDuration = intGameDuration;
    }

    public IntGameDuration getIntGameDuration() {
        if (intGameDuration == null) {
            return intGameDuration = new IntGameDuration();
        }
        return intGameDuration;
    }

    public ArrayList<IntSquare> getIntSquares() {
        if (intSquares == null)
            return intSquares = new ArrayList<>();
        return intSquares;
    }

    public void setIntSquares(ArrayList<IntSquare> intSquares) {
        this.intSquares = intSquares;
    }

    public int getRevealedCellCount() {
        return revealedCellCount;
    }

    public void setRevealedCellCount(int revealedCellCount) {
        this.revealedCellCount = revealedCellCount;
    }

    public boolean isCanPlay() {
        return canPlay;
    }

    public void setCanPlay(boolean canPlay) {
        this.canPlay = canPlay;
    }
}
