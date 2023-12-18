package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.ArrayList;

public class Utility {
    public static String padLeft(String inputString, int length, String padChar) {
        return padChar.repeat(length) + inputString;
    }

    public static String padRight(String inputString, int length, String padChar) {
        return inputString + padChar.repeat(length);
    }

    public static long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public static int getRunningTimeInSeconds(long startTime, long endTime) {
        return (int) ((endTime - startTime) / 1000);
    }

    public static boolean isValidString(String input) {
        return input != null && !input.isBlank() && !input.isEmpty();
    }

    public static ArrayList<IntSquare> cellsToSquares(Cell[][] cells) {
        ArrayList<IntSquare> squares = new ArrayList<>();
        IntSquare intSquare = null;
        for (int row = 0; row < cells.length; row++) {
            for (int column = 0; column < cells[row].length; column++) {

                Cell cell = cells[row][column];

                intSquare = new IntSquare();

                intSquare.setRowNumber(row);
                intSquare.setColumnNumber(column);

                if (cell.getMine())
                    intSquare.setCellContent(Constant.MINE_CELL_SYMBOLS);
                else if (cell.getNeighbours() > 0)
                    intSquare.setCellContent(cell.getNeighbours() + "");
                else {
                    intSquare.setCellContent(Constant.EMPTY_CELL_SYMBOLS);
                }

                intSquare.setFlagged(cell.getFlagged());
                intSquare.setRevealed(cell.getRevealed());

                squares.add(intSquare);
            }
        }
        return squares;
    }

    public static Cell[][] squaresToCells(ArrayList<IntSquare> intSquares) {
        Cell[][] cells = new Cell[Constant.GRID_SIZE][Constant.GRID_SIZE];
        Cell cell = null;
        for (int i = 0; i < intSquares.size(); i++) {

                IntSquare square= intSquares.get(i);

                cell = new Cell();

                if (Constant.MINE_CELL_SYMBOLS.equalsIgnoreCase(square.getCellContent().trim())){
                    cell.setMine(true);
                }  else if (!square.getCellContent().isEmpty() && !square.getCellContent().isBlank() && !Constant.MINE_CELL_SYMBOLS.equalsIgnoreCase(square.getCellContent())){
                    cell.setNeighbours(Integer.parseInt(square.getCellContent().trim()));
                } else {
                    cell.setNeighbours(0);
                }

                cell.setFlagged(square.isFlagged());
                cell.setRevealed(square.isRevealed());

                cells[square.getRowNumber()][square.getColumnNumber()] = cell;
        }
        return cells;
    }

}
