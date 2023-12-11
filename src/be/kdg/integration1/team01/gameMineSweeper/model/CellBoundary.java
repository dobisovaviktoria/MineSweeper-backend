package be.kdg.integration1.team01.gameMineSweeper.model;

import be.kdg.integration1.team01.gameMineSweeper.view.TextConstant;

public class CellBoundary {
    private int minRow;
    private int maxRow;
    private int minColumn;
    private int maxColumn;

    public CellBoundary(int minRow, int maxRow, int minColumn, int maxColumn) {
        setMinRow(minRow);
        setMaxRow(maxRow);
        setMinColumn(minColumn);
        setMaxColumn(maxColumn);
    }

    public int getMinRow() {
        return minRow;
    }

    public void setMinRow(int minRow) {
        if (checkPoint(minRow))
            this.minRow = minRow;
    }

    public int getMaxRow() {
        return maxRow;
    }

    public void setMaxRow(int maxRow) {
        if (checkPoint(maxRow))
            this.maxRow = maxRow;
    }

    public int getMinColumn() {
        return minColumn;
    }

    public void setMinColumn(int minColumn) {
        if (checkPoint(minColumn))
            this.minColumn = minColumn;
    }

    public int getMaxColumn() {
        return maxColumn;
    }

    public void setMaxColumn(int maxColumn) {
        if (checkPoint(maxColumn))
            this.maxColumn = maxColumn;
    }

    private boolean checkPoint(int point) {
        if (point >= 0)
            return true;
        else
            System.err.println(TextConstant.INVALID_POINT);
        return false;
    }
}
