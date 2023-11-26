package be.kdg.integration1.team01.gameMineSweeper;

import be.kdg.integration1.team01.gameMineSweeper.model.ScreenBoard;
import be.kdg.integration1.team01.gameMineSweeper.model.Select;

public class MineSweeper {
    static ScreenBoard screenBoard;
    public static void main(String[] args) {
//        Player newPlayer = new Player(null,"Eren Yeager", 89);
//        Insert.insertPlayer(newPlayer);
//        Select.showHighScores();
        screenBoard = new ScreenBoard();
        screenBoard.start();

    }
}
