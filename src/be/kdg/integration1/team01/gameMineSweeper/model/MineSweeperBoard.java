package be.kdg.integration1.team01.gameMineSweeper.model;

public class MineSweeperBoard {
    private int gridSize;
    private int mineCount;
    private int revealedCellCount;
    private Cell[][] cells;

    private Player player;

    public MineSweeperBoard(int gridSize, int mineCount) {
        this.gridSize = gridSize;
        this.mineCount = mineCount;
    }

    public void initMineSweeperGridBoard() {

        player = new Player();
    }

    public boolean isInputPositionValid(int row, int column) {
        return true;
    }

    public boolean isCellRevealed(int row, int column) {
        return true;
    }

    public boolean isCellMine(int row, int column) {
        return true;
    }

    public boolean isCellFlagged(int row, int column) {
        return true;
    }

    public void changeFlagCell(int row, int column) {

    }

    public void addMines(Cell[][] cells) {

    }

    public boolean isWon() {
        return false;
    }

    public void revealAllNeighbours() {

    }
}


