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
        return true;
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
        return true;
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
        return true;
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
        int[] alreadyPicked = new int[mineCount];
        boolean alreadyInArray = false;
        for (int number = 0; number < mineCount; number++) {
            int whichCell = random.nextInt(1, gridSize*gridSize);
            for (int element = 0; element < alreadyPicked.length; element++) {
                if (whichCell == alreadyPicked[element]){
                    alreadyInArray = true;
                    break;
                }
            }
            if (!alreadyInArray){
                cells[whichCell/gridSize][whichCell%gridSize].setMineCell();
                alreadyPicked[number] = whichCell;
            } else {
                number--;
            }
        }
    }

    /**
     * Add mine and neighbours.
     * 1. Checking if the cells[row][column]
     *      is not mine then add mine.
     *
     * @param row    the row
     * @param column the column
     */
    public void addMineAndNeighbours(int row, int column){

    }

    /**
     * Is won boolean.
     * The player is won when reveal all cells
     * some cells will be mines so cells + mine
     *
     * @return the boolean
     */
    public boolean isWon() {
        return false;
    }

    /**
     * Reveal all neighbours.
     */
    public void revealAllNeighbours() {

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

    /**
     * Position to list index.
     * List index is starting from 0
     * The player enters row and column starting from 1
     *
     * @return index
     */
    private int positionToListIndex(int value){
        return value - 1;
    }
}


