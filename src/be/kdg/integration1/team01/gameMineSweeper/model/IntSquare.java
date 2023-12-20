package be.kdg.integration1.team01.gameMineSweeper.model;

public class IntSquare {
    private int id;
    private int boardId;
    private int rowNumber;
    private int columnNumber;
    private boolean isRevealed;
    private boolean isMine;
    private boolean isFlagged;
    private int neighbours;

    public IntSquare() {
    }

    public IntSquare(int id, int boardId, int rowNumber, int columnNumber, boolean isRevealed, boolean isMine, boolean isFlagged, int neighbours) {
        this.id = id;
        this.boardId = boardId;
        this.rowNumber = rowNumber;
        this.columnNumber = columnNumber;
        this.isRevealed = isRevealed;
        this.isMine = isMine;
        this.isFlagged = isFlagged;
        this.neighbours = neighbours;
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

    public int getRowNumber() {
        return rowNumber;
    }

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }

    public int getColumnNumber() {
        return columnNumber;
    }

    public void setColumnNumber(int columnNumber) {
        this.columnNumber = columnNumber;
    }

    public boolean isRevealed() {
        return isRevealed;
    }

    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    public boolean isFlagged() {
        return isFlagged;
    }

    public void setFlagged(boolean flagged) {
        isFlagged = flagged;
    }

    public boolean isMine() {
        return isMine;
    }

    public void setMine(boolean mine) {
        isMine = mine;
    }

    public int getNeighbours() {
        return neighbours;
    }

    public void setNeighbours(int neighbours) {
        this.neighbours = neighbours;
    }
}
