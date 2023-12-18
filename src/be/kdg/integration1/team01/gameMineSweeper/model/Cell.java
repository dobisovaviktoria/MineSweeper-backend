package be.kdg.integration1.team01.gameMineSweeper.model;

public class Cell {
    private boolean isRevealed;
    private boolean isMine;
    private boolean isFlagged;
    private int neighbours;

    /**
     * Changing the status of isRevealed to true
     */
    public void reveal() {
        isRevealed = true;
    }

    public boolean getRevealed() {
        return isRevealed;
    }

    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    public void setMine(boolean mine) {
        isMine = mine;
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

    /**
     * Toggle the value of isFlagged
     * If the value is true then change it to false
     * If the value is false then change it to true
     */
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

    public void setNeighbours(int neighbours) {
        this.neighbours = neighbours;
    }

    /**
     * toString to return the value of the cell.
     * If isRevealed -> if isMine then return M else if neighbours > 0 return neighbours else return " "
     * If not isRevealed -> if isFlagged then return F else return ?
     */
    @Override
    public String toString() {
        if (isRevealed) {
            if (isMine) {
                return Ansi.Red.colorize(Constant.MINE_CELL_SYMBOLS);
            } else if (neighbours > 0) {
                return Ansi.Blue.colorize("" + neighbours);
            } else {
                return Constant.EMPTY_CELL_SYMBOLS;
            }
        } else {
            if (isFlagged) {
                return Ansi.Yellow.colorize(Constant.FLAG_CELL_SYMBOLS);
            } else {
                return Ansi.Green.colorize(Constant.UNREVEALED_CELL_SYMBOLS);
            }
        }
    }
}

