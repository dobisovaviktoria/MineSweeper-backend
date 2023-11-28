package be.kdg.integration1.team01.gameMineSweeper.model;

public class Player {
    private String id;
    private String name;
    private String score;
    private String score_time;
    private String board_dimension;

    public Player() {

    }

    public Player(String name , String score, String score_time, String board_dimension) {
        setName(name);
        this.score = score;
        this.score_time = score_time;
        this.board_dimension = board_dimension;
    }

    public Player(String name , String score, String score_time) {
        this(name,score,score_time,"");
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank() && !name.isEmpty()) {
            this.name = name;
        } else {
            System.err.println(TextConstant.NAME_INVALID);
        }
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
            this.score = score;
    }

    public String getScore_time() {
        return score_time;
    }

    public void setScore_time(String score_time) {
        this.score_time = score_time;
    }

    public String getBoard_dimension() {
        return board_dimension;
    }

    public void setBoard_dimension(String board_dimension) {
        this.board_dimension = board_dimension;
    }
}
