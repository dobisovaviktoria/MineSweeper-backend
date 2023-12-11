package be.kdg.integration1.team01.gameMineSweeper.model;

import java.sql.Timestamp;
import java.util.ArrayList;

public class IntBoard {
    private int id;
    private int playerId;
    private int rowCount;
    private int columnCount;
    private int score;
    private String level = "1";
    private String createdAt;
    private ArrayList<IntGameDuration> intGameDurations;
    private IntGameDuration intGameDuration;
    private ArrayList<IntSquare> intSquares;

    public IntBoard() {
    }

    public IntBoard(int id, int playerId, int rowCount, int columnCount, int score, String level, String createdAt) {
        this.id = id;
        this.playerId = playerId;
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.score = score;
        this.level = level;
        this.createdAt = createdAt;
    }

    public IntBoard(int id, int playerId, int rowCount, int columnCount, int score, String level) {
        this(id, playerId, rowCount, columnCount, score, level, new Timestamp(System.currentTimeMillis()).toString());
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

    public ArrayList<IntGameDuration> getIntGameDurations() {
        if (intGameDurations == null)
            return intGameDurations = new ArrayList<IntGameDuration>();
        return intGameDurations;
    }

    public void setIntGameDurations(ArrayList<IntGameDuration> intGameDurations) {
        this.intGameDurations = intGameDurations;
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
            return intSquares = new ArrayList<IntSquare>();
        return intSquares;
    }

    public void setIntSquares(ArrayList<IntSquare> intSquares) {
        this.intSquares = intSquares;
    }
}
