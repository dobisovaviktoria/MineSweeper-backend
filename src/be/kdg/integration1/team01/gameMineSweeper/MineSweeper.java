package be.kdg.integration1.team01.gameMineSweeper;

import be.kdg.integration1.team01.gameMineSweeper.model.Insert;
import be.kdg.integration1.team01.gameMineSweeper.model.Player;
import be.kdg.integration1.team01.gameMineSweeper.model.ScreenBoard;

import java.util.Scanner;

public class MineSweeper {
    static ScreenBoard screenBoard;
    public static void main(String[] args) {
        Player newPlayer = new Player(null,"Eren Yeager", 89);
        Insert.insertPlayer(newPlayer);
        screenBoard = new ScreenBoard();
        screenBoard.start();

    }
}
