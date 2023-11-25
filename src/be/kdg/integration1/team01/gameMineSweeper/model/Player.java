package be.kdg.integration1.team01.gameMineSweeper.model;

public class Player {
    private String id;
    private String name;
    private int score;

    public Player() {

    }

    public Player(String id, String name , int score) {
        this.id = id;
        setName(name);
        this.score = score;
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

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
            this.score = score;
    }
}
