package be.kdg.integration1.team01.gameMineSweeper;

import be.kdg.integration1.team01.gameMineSweeper.model.ScreenBoard;

import java.util.Scanner;

public class MineSweeper {

    // This is a test comment
    static ScreenBoard screenBoard;
    static Scanner keyboard;
    public static void main(String[] args) {

        keyboard = new Scanner(System.in);
        screenBoard = new ScreenBoard();
        screenBoard.start();
    }
}
