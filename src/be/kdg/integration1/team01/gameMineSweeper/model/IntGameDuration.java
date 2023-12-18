package be.kdg.integration1.team01.gameMineSweeper.model;

public class IntGameDuration {
    private int id;
    private int boardId;
    private float duration;

    public IntGameDuration() {
    }

    public IntGameDuration(int id, int boardId, float duration) {
        this.id = id;
        this.boardId = boardId;
        this.duration = duration;
    }

    public IntGameDuration(int boardId, float duration) {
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

    public float getDuration() {
        return duration;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }
}
