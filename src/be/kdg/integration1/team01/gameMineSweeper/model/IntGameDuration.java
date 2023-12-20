package be.kdg.integration1.team01.gameMineSweeper.model;

public class IntGameDuration {
    private int id;
    private int boardId;
    private int duration;

    public IntGameDuration() {
    }

    public IntGameDuration(int id, int boardId, int duration) {
        this.id = id;
        this.boardId = boardId;
        this.duration = duration;
    }

    public IntGameDuration(int boardId, int duration) {
        this(0, boardId, duration);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBoardId() {
        return boardId;
    }

    public void setBoardId(int boardId) {
        this.boardId = boardId;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
