package be.kdg.integration1.team01.gameMineSweeper.model;

public class Cell {
    private boolean isRevealed;
    private boolean isMine;
    private boolean isFlagged;
    private int neighbours;

    public void reveal() {
        isRevealed = true;
    }

    public boolean getRevealed() {
        return isRevealed;
    }

    public void setMineCell() {
        isMine = true;
    }

    public void addNeighbour() {
        neighbours++;
    }

    public boolean getMine() {
        return isMine;
    }

    public void toggleFlagged() {
        isFlagged = !isFlagged;
    }

    public boolean getFlagged() {
        return isFlagged;
    }

    public void setFlagged(boolean flagged) {
        isFlagged = flagged;
    }

    public int getNeighbours() {
        return neighbours;
    }

    @Override
    public String toString() {
        return "?";
    }
}

