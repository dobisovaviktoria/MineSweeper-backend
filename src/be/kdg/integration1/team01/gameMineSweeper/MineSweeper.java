package be.kdg.integration1.team01.gameMineSweeper;

import be.kdg.integration1.team01.gameMineSweeper.model.ManageScreen;

public class MineSweeper {
    static ManageScreen manageScreen;
    public static void main(String[] args) {
//        Player newPlayer = new Player(null,"Eren Yeager", 89);
//        Insert.insertPlayer(newPlayer);
//        Select.showHighScores();
        manageScreen = new ManageScreen();
        manageScreen.start();

    }
}
