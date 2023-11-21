package be.kdg.integration1.team01.gameMineSweeper.model;

public class MineSweeperBoard {
    private int gridSize;
    private int mineCount;
    private int revealedCellCount;
    private Cell[][] cells;

    public MineSweeperBoard(int gridSize, int mineCount) {
        this.gridSize = gridSize;
        this.mineCount = mineCount;
        initMineSweeperGridBoard();
    }

    public void initMineSweeperGridBoard() {

        /*
         * Declaration of empty cells based on GRID SIZE
         * */
        cells = new Cell[gridSize][gridSize];

        /*
         * Declaration of empty inner cells
         * */
        for (int row = 0; row < gridSize; row++) {
            for (int column = 0; column < gridSize; column++) {
                cells[row][column] = new Cell();
            }
        }
    }

    public boolean isInputPositionValid(int row, int column) {
        if (row > 0 && row <= gridSize && column > 0 && column <= gridSize)
            return true;
        return false;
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

    public Cell[][] getCells() {
        return cells;
    }

    public int getRevealedCellCount() {
        return revealedCellCount;
    }

    private int positionToListIndex(int value){
        return value - 1;
    }
}


