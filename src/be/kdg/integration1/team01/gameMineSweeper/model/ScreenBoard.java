package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.Random;
import java.util.Scanner;

public class ScreenBoard {
    private final Scanner keyboard;
    private final MineSweeperBoard mineSweeperBoard;
    public static final int GRID_SIZE = 9;
    public static final int MINE_COUNT = 10;
    protected Player player;

    public ScreenBoard() {
        keyboard = new Scanner(System.in);
        mineSweeperBoard = new MineSweeperBoard(GRID_SIZE, MINE_COUNT);
        player = new Player();
    }

    public void start() {
        DisplayView.displayAskPlayerInformation();
        getPlayerInformation();

        while (!mineSweeperBoard.isWon()){
        switchScreen(ScreenName.MineSweeperBoard);
        }
    }

    public void playGame() {
        DisplayView.displayMineSweeperBoard(mineSweeperBoard.getCells(), MINE_COUNT, mineSweeperBoard.getRevealedCellCount());
        getInputPosition();
    }

    public void getInputPosition(){
        DisplayView.displayAskUserRowNumber();
        int row = keyboard.nextInt();
        DisplayView.displayAskUserColumnNumber();
        int column = keyboard.nextInt();
        if (mineSweeperBoard.isInputPositionValid(row,column)){
            System.out.println("Still working on it");
        }else {
            DisplayView.displayInvalidPosition(GRID_SIZE);
            getInputPosition();
        }
    }

    public void switchScreen(ScreenName screenName) {
        ScreenName tempScreenName;
        switch (screenName) {
            case MainScreen -> {
                DisplayView.displayMainScreen();
                int input = keyboard.nextInt();
                tempScreenName = convertMainScreenNumberToName(input);
                switchScreen(tempScreenName);
            }
            case HelpScreen -> {
                DisplayView.displayHelpScreen();
                getUserInputAndSwitchScreen();
            }
            case RulesScreen -> {
                DisplayView.displayRulesScreen();
                getUserInputAndSwitchScreen();
            }
            case MineSweeperBoard -> {
                DisplayView.displayMineSweeperBoardTitle();
                playGame();
            }
            case LeaderboardScreen -> {
                DisplayView.displayLeaderBoard(null);
                getUserInputAndSwitchScreen();
            }
            case Exit -> System.exit(0);
            default -> DisplayView.displayInvalidCommand();
        }
    }

    private void getUserInputAndSwitchScreen() {
        int input = keyboard.nextInt();
        ScreenName screenName = convertScreenNumberToName(input);
        switchScreen(screenName);
    }

    private ScreenName convertMainScreenNumberToName(int userInput) {
        return switch (userInput) {
            case 1 -> ScreenName.RulesScreen;
            case 2 -> ScreenName.HelpScreen;
            case 3 -> ScreenName.LeaderboardScreen;
            case 4 -> ScreenName.MineSweeperBoard;
            case 0 -> ScreenName.Exit;
            default -> ScreenName.MainScreen;
        };
    }

    private ScreenName convertScreenNumberToName(int userInput) {
        return switch (userInput) {
            case 0 -> ScreenName.Exit;
            default -> ScreenName.MainScreen;
        };
    }

    public boolean isInputScreenOptionValid(int userInput, ScreenName screenName) {
        return true;
    }

    public void getPlayerInformation() {
        String playerName = keyboard.nextLine();
        if (playerName == null || playerName.isEmpty() || playerName.isBlank()) {
            Random random = new Random();
            playerName = TextConstant.DEFAULT_PLAYER_NAME + random.nextInt(1000);
        }
        player.setName(playerName);
    }
}

