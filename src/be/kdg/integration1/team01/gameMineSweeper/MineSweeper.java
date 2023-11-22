package be.kdg.integration1.team01.gameMineSweeper;

import be.kdg.integration1.team01.gameMineSweeper.model.ScreenBoard;

import java.util.Scanner;

public class MineSweeper {
    static ScreenBoard screenBoard;
    public static void main(String[] args) {

        screenBoard = new ScreenBoard();
        screenBoard.start();
    }
}
