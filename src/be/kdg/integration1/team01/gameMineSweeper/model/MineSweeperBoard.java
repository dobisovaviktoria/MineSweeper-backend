package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.Random;

/**
 * The type Mine sweeper board.
 */
public class MineSweeperBoard {
    private int gridSize;
    private int mineCount;
    private int revealedCellCount;
    private int mineCellCount;
    private Cell[][] cells;

    /**
     * Instantiates a new Mine sweeper board - constructor.
     *
     * @param gridSize  the grid size
     * @param mineCount the mine count
     */
    public MineSweeperBoard(int gridSize, int mineCount) {
        this.gridSize = gridSize;
        this.mineCount = mineCount;
        initMineSweeperGridBoard();
    }

    /**
     * Init values to start the game
     * It could be used to reset the game when needed
     */
    public void initMineSweeperGridBoard() {
        revealedCellCount = 0;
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
        addMines(cells);
        addNeighbours(cells);
    }

    /**
     * Is player input position valid boolean.
     * Checking if the row and column within
     * the board range, the reference for checking
     * is gridSize
     *
     * @param row    the row
     * @param column the column
     * @return the boolean
     */
    public boolean isInputPositionValid(int row, int column) {
        if (row > 0 && row <= gridSize && column > 0 && column <= gridSize)
            return true;
        return false;
    }

    /**
     * Is cell revealed boolean.
     * Checking if the cells[row][column]
     * is revealed (is opened)
     *
     * @param row    the row
     * @param column the column
     * @return the boolean
     */
    public boolean isCellRevealed(int row, int column) {
        return cells[row][column].getRevealed();
    }

    /**
     * Reveal cell.
     *
     * @param row    the row
     * @param column the column
     */
    public void revealCell(int row, int column) {
        cells[row][column].reveal();
    }

    /**
     * Reveal all cells.
     *
     */
    public void revealAllCells() {
        for (int row = 0; row < gridSize; row++) {
            for (int column = 0; column < gridSize; column++) {
                cells[row][column].reveal();
            }
        }
    }

    /**
     * Get cell neighbours.
     *
     * @param row    the row
     * @param column the column
     */
    public int getCellNeighbours(int row, int column) {
        return  cells[row][column].getNeighbours();
    }

    /**
     * Is cell mine boolean.
     * Checking if the cells[row][column]
     * is mine
     *
     * @param row    the row
     * @param column the column
     * @return the boolean
     */
    public boolean isCellMine(int row, int column) {
        return cells[row][column].getMine();
    }

    /**
     * Is cell flagged boolean.
     * Checking if the cells[row][column]
     * is flagged
     *
     * @param row    the row
     * @param column the column
     * @return the boolean
     */
    public boolean isCellFlagged(int row, int column) {
        return cells[row][column].getFlagged();
    }

    /**
     * Change flag cell.
     * Changing the flag state
     * by changing cells[row][column]
     * flag value, you should use
     * toggleFlagged method in Cell class
     *
     * @param row    the row
     * @param column the column
     */
    public void changeFlagCell(int row, int column) {
        cells[row][column].toggleFlagged();
    }

    /**
     * Set flag cell.
     *
     * @param row    the row
     * @param column the column
     */
    public void setFlagCell(int row, int column) {
        cells[row][column].setFlagged(true);
    }

    /**
     * Add mines.
     * Loop over cells to add mines to the board
     * using addMineAndNeighbours method
     *
     * @param cells the cells
     */
    public void addMines(Cell[][] cells) {
        Random random = new Random();
        for (int number = 0; number < mineCount; number++) {
            int row = random.nextInt(gridSize);
            int column = random.nextInt(gridSize);
            if (cells[row][column].getMine()) {
                checkCellMine(row, column, random);
            } else {
                cells[row][column].setMineCell();
            }
        }
    }

    private void checkCellMine(int row, int column, Random random) {
        row = random.nextInt(gridSize);
        column = random.nextInt(gridSize);
        if (cells[row][column].getMine()) {
            checkCellMine(row, column, random);
        }
        else {
            cells[row][column].setMineCell();
        }
    }

    /**
     * Add neighbours.
     * Check all neighbours of the cell
     * and returns the number of neighbours containing a mine
     */
    public void addNeighbours(Cell[][] cells){
        for (int row = 0; row < gridSize; row++) {
            for (int column = 0; column < gridSize; column++) {

                int numberOfNeighbours = 0;
                int minRow = Math.max(0 , row - 1);
                int maxRow = Math.min(gridSize - 1 , row + 1);
                int minColumn = Math.max(0 , column - 1);
                int maxColumn = Math.min(gridSize - 1 , column + 1);

                for (int x = minRow; x <= maxRow; x++) {
                    for (int y = minColumn; y <= maxColumn; y++) {
                        if (cells[x][y].getMine()) {
                            numberOfNeighbours++;
                        }
                    }
                }
               cells[row][column].setNeighbours(numberOfNeighbours);
            }
        }
    }

    /**
     * Is won boolean.
     * The player is won when reveal all cells
     * some cells will be mines so cells + mine
     *
     * @return the boolean
     */
    public boolean isWon() {
        return (revealedCellCount + mineCount) == (gridSize * gridSize);
    }

    /**
     * Reveal all neighbours.
     */
    public void revealAllNeighbours(int row, int column, Player player) {
        int minRow = Math.max(0 , row - 1);
        int maxRow = Math.min(gridSize - 1 , row + 1);
        int minColumn = Math.max(0 , column - 1);
        int maxColumn = Math.min(gridSize - 1 , column + 1);

        for (int x = minRow; x <= maxRow; x++) {
            for (int y = minColumn; y <= maxColumn; y++) {
                if (!cells[x][y].getMine() && !cells[x][y].getRevealed()) {
                    cells[x][y].reveal();
                    player.setScore(player.getScore()+ManageScreen.POINTS_VALUE);
                    revealedCellCount++;
                    if (cells[x][y].getNeighbours() == 0){
                        revealAllNeighbours(x, y, player);
                    }
                }
            }
        }
    }

    /**
     * Get cells cell [ ] [ ].
     *
     * @return the cell [ ] [ ]
     */
    public Cell[][] getCells() {
        return cells;
    }

    /**
     * Gets revealed cell count.
     *
     * @return the revealed cell count
     */
    public int getRevealedCellCount() {
        return revealedCellCount;
    }

    public void increaseRevealedCellCount(){
        revealedCellCount++;
    }

    public void setRevealedCellCount(int revealedCellCount) {
        this.revealedCellCount = revealedCellCount;
    }
}


