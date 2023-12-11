package be.kdg.integration1.team01.gameMineSweeper.model;

public class IntGameDuration {
    private int id;
    private int board_id;
    private float duration;

    public IntGameDuration() {
    }

    public IntGameDuration(int id, int board_id, float duration) {
        this.id = id;
        this.board_id = board_id;
        this.duration = duration;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBoard_id() {
        return board_id;
    }

    public void setBoard_id(int board_id) {
        this.board_id = board_id;
    }

    public float getDuration() {
        return duration;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }
}
