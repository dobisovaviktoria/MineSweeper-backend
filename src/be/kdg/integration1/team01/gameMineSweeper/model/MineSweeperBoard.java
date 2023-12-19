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
    private Random random;

    /**
     * Instantiates a new Mine sweeper board - constructor.
     *
     * @param gridSize  the grid size
     * @param mineCount the mine count
     */
    public MineSweeperBoard(int gridSize, int mineCount) {
        this.gridSize = gridSize;
        this.mineCount = mineCount;
        random = new Random();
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
        revealedCellCount = 0;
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
    public boolean isRevealedCell(int row, int column) {
        return !cells[row][column].getRevealed();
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
        return cells[row][column].getNeighbours();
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
    public boolean isMineCell(int row, int column) {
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
    public boolean isFlaggedCell(int row, int column) {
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
        for (int number = 0; number < mineCount; number++) {
            assignUniqueMineCell();
        }
    }

    private void assignUniqueMineCell() {
        int row, column;
        do {
            row = random.nextInt(gridSize);
            column = random.nextInt(gridSize);
        } while (cells[row][column].getMine());

        cells[row][column].setMineCell();
    }

    /**
     * Add neighbours.
     * Check all neighbours of the cell
     * and returns the number of neighbours containing a mine
     */
    public void addNeighbours(Cell[][] cells) {
        for (int row = 0; row < gridSize; row++) {
            for (int column = 0; column < gridSize; column++) {

                int numberOfNeighbours = 0;
                CellBoundary cb = getCellBoundary(row, column);

                for (int x = cb.getMinRow(); x <= cb.getMaxRow(); x++) {
                    for (int y = cb.getMinColumn(); y <= cb.getMaxColumn(); y++) {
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
     * Check unrevealed cell
     * If cell is unrevealed
     * and the neighbours must NOT be ZERO (ZERO neighbour means EMPTY cell)
     * then reveal that cell
     * and increase revealed cell counter
     *
     * @param row    the row
     * @param column the column
     * @return the boolean
     */
    public boolean handleUnrevealedCell(int row, int column) {
        if (isRevealedCell(positionToListIndex(row), positionToListIndex(column)) &&
                getCellNeighbours(positionToListIndex(row), positionToListIndex(column)) != 0) {

            revealCell(positionToListIndex(row), positionToListIndex(column));
            increaseRevealedCellCount();

            return true;
        }
        return false;
    }

    /**
     * Check revealed cell
     * If cell is revealed
     * and the neighbours must be ZERO.
     * ZERO neighbour means EMPTY cell
     * then reveal that cell
     * and increase revealed cell counter
     *
     * @param row    the row
     * @param column the column
     * @return the boolean
     */
    public boolean checkRevealedCell(int row, int column) {
        if (isRevealedCell(positionToListIndex(row), positionToListIndex(column)) &&
                getCellNeighbours(positionToListIndex(row), positionToListIndex(column)) == 0) {
            revealAllNeighbours(positionToListIndex(row), positionToListIndex(column));
            return true;
        }
        return false;
    }


    public boolean handleWin() {
        if (isWon()) {
            revealAllCells();
            return true;
        }

        return false;
    }

    public boolean handleMineCell(int row, int column) {
        if (isMineCell(positionToListIndex(row), positionToListIndex(column))) {
            revealAllCells();
            return true;
        }
        return false;
    }

    /**
     * Reveal all neighbours.
     */
    public void revealAllNeighbours(int row, int column) {
        CellBoundary cb = getCellBoundary(row, column);

        for (int x = cb.getMinRow(); x <= cb.getMaxRow(); x++) {
            for (int y = cb.getMinColumn(); y <= cb.getMaxColumn(); y++) {
                if (!cells[x][y].getMine() && !cells[x][y].getRevealed()) {
                    cells[x][y].reveal();
                    revealedCellCount++;
                    if (cells[x][y].getNeighbours() == 0) {
                        revealAllNeighbours(x, y);
                    }
                }
            }
        }
    }

    public MineSweeperState gameMove(int row, int column) {
        /* Check if the values with the range of the board
         * if they are, the cell gets revealed
         * if not, asks for input once again
         */
        if (isInputPositionValid(row, column)) {
            /*
             * Check if cell is not revealed to reveal it
             * */
            if (handleUnrevealedCell(row, column)) {

                if (handleWin()) {
                    return MineSweeperState.WonGame;
                }

                if (handleMineCell(row, column)) {
                    return MineSweeperState.MineCell;
                }

                return MineSweeperState.ContinuePlaying;
            } else {
                checkRevealedCell(row, column);
                return MineSweeperState.RevealedNeighbours;
            }
        }
        return MineSweeperState.InvalidPosition;
    }

    private CellBoundary getCellBoundary(int row, int column) {
//        int minRow = Math.max(0, row - 1);
//        int maxRow = Math.min(gridSize - 1, row + 1);
//        int minColumn = Math.max(0, column - 1);
//        int maxColumn = Math.min(gridSize - 1, column + 1);
        return new CellBoundary(
                Math.max(0, row - 1),
                Math.min(gridSize - 1, row + 1),
                Math.max(0, column - 1),
                Math.min(gridSize - 1, column + 1)
        );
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
     * Gets mine cell count.
     *
     * @return the mine cell count
     */
    public int getMineCellCount() {
        return mineCellCount;
    }

    public void increaseRevealedCellCount() {
        revealedCellCount++;
    }

    public void setRevealedCellCount(int revealedCellCount) {
        this.revealedCellCount = revealedCellCount;
    }

    public void setCells(Cell[][] cells) {
        this.cells = cells;
    }

    public void countRevealedCells() {
        revealedCellCount = 0;
        for (int row = 0; row < cells.length; row++) {
            for (int column = 0; column < cells[row].length; column++) {
                if (cells[row][column].getRevealed() && !cells[row][column].getMine()) {
                    increaseRevealedCellCount();
                }
            }
        }
    }

    /**
     * Position to list index.
     * List index is starting from 0
     * The player enters row and column starting from 1
     *
     * @return index
     */
    private int positionToListIndex(int value) {
        return value - 1;
    }

    private void asciiBoard(StringBuilder result, int padding, int ultimatePadding, String char1, String char2, String char3, String char4) {
        result.append(Utility.padRight("", padding, " "));
        result.append(char1);
        for (int numberOfCells = 0; numberOfCells < gridSize; numberOfCells++) {
            for (int lengthOfCells = 0; lengthOfCells < ultimatePadding; lengthOfCells++) {
                result.append(char2);
                if (numberOfCells == gridSize - 1 && lengthOfCells == ultimatePadding - 1) {
                    result.append(char3);
                }
            }
            if (numberOfCells != gridSize - 1) {
                result.append(char4);
            }
        }
        result.append("\n");
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        int padding2 = 2;
        int padding3 = 3;
        int padding4 = 4;
        int ultimatePadding = padding2 + padding3 + 2;

        /*
         * Get grid size from cells.length
         */
        int gridSize = cells.length;

        result.append("\n");

        /*
         * Print numbers at the top
         */
        result.append(Utility.padRight("", padding4, " "));
        for (int number = 0; number < gridSize; number++) {
            result.append(Utility.padLeft(" ", padding3, " "));
            result.append(Utility.padRight((number + 1) + "", padding3, " "));
        }
        result.append("\n");

        /*
         * Print the upper row
         */

        asciiBoard(result, padding4, ultimatePadding, Ansi.LIGHT_DOWN_RIGHT, Ansi.LIGHT_LINE_HORIZONTAL, Ansi.LIGHT_DOWN_LEFT, Ansi.LIGHT_DOWN_HORIZONTAL);

        /*
         * Print cells value within a box
         */
        for (int row = 0; row < gridSize; row++) {
            result.append(Utility.padRight((row + 1) + "", padding3, " "));
            for (int column = 0; column < gridSize; column++) {
                result.append(Ansi.LIGHT_LINE_VERTICAL);
                result.append(Utility.padLeft(" ", padding2, " "));
                result.append(Utility.padRight(cells[row][column].toString(), padding3, " "));
            }
            result.append(Ansi.LIGHT_LINE_VERTICAL);
            result.append("\n");

            if (row != (gridSize - 1)) {
                asciiBoard(result, padding4, ultimatePadding, Ansi.LIGHT_VERTICAL_RIGHT, Ansi.LIGHT_LINE_HORIZONTAL, Ansi.LIGHT_VERTICAL_LEFT, Ansi.LIGHT_VERTICAL_HORIZONTAL);
            } else {
                asciiBoard(result, padding4, ultimatePadding, Ansi.LIGHT_UP_RIGHT, Ansi.LIGHT_LINE_HORIZONTAL, Ansi.LIGHT_UP_LEFT, Ansi.LIGHT_UP_HORIZONTAL);
            }
        }

        for (int i = 0; i < gridSize; i++) {
            result.append(String.format("%-9s", "---"));
        }
        result.append("\n");

        return result.toString();
    }
}


