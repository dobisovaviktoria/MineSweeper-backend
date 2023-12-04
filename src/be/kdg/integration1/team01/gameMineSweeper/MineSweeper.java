package be.kdg.integration1.team01.gameMineSweeper;

import be.kdg.integration1.team01.gameMineSweeper.model.ManageScreen;

public class MineSweeper {
    static ManageScreen manageScreen;

    public static void main(String[] args) {
        manageScreen = new ManageScreen();
        manageScreen.start();
    }
}
