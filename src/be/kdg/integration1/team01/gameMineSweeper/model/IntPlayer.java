package be.kdg.integration1.team01.gameMineSweeper.model;

import be.kdg.integration1.team01.gameMineSweeper.view.TextConstant;

import java.util.ArrayList;

public class IntPlayer {
    private int id;
    private String firstName;
    private String lastName;
    private ArrayList<IntBoard> intBoards;
    private IntBoard intBoard;

    public IntPlayer() {
    }

    public IntPlayer(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        if (firstName != null)
            return firstName.toUpperCase();
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (isNameValid(firstName))
            this.firstName = firstName;
    }

    public String getLastName() {
        if (lastName != null)
            return lastName.toUpperCase();
        return lastName;
    }

    public void setLastName(String lastName) {
        if (isNameValid(lastName))
            this.lastName = lastName;
    }

    public ArrayList<IntBoard> getIntBoards() {
        if (intBoards == null)
            return intBoards = new ArrayList<IntBoard>();
        return intBoards;
    }

    public void setIntBoards(ArrayList<IntBoard> intBoards) {
        this.intBoards = intBoards;
    }

    public IntBoard getIntBoard() {
        if (intBoard == null)
            return intBoard = new IntBoard();
        return intBoard;
    }

    public void setIntBoard(IntBoard intBoard) {
        this.intBoard = intBoard;
    }

    public String getFullName() {
        return String.format("%s %s", getFirstName(), getLastName());
    }

    private boolean isNameValid(String name) {
        if (name != null && !name.isBlank() && !name.isEmpty()) {
            return true;
        } else {
            System.err.println(TextConstant.NAME_INVALID);
        }
        return false;
    }
}
