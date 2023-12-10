package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * The type Screen board.
 */
public class ScreenManager {
    private final Scanner keyboard;
    private final MineSweeperBoard mineSweeperBoard;
    protected Player player;
    private ScreenName currentScreen;

    /**
     * Instantiates a new Screen board - constructor.
     */
    public ScreenManager() {
        keyboard = new Scanner(System.in);
        mineSweeperBoard = new MineSweeperBoard(Constant.GRID_SIZE, Constant.MINE_COUNT);
        player = new Player();
        player.setBoard_dimension((Constant.GRID_SIZE * Constant.GRID_SIZE) + "");
    }

    /**
     * Start.
     * The screens of the game are starting from here
     */
    public void start() {
        DisplayConsoleView.displayAskPlayerInformation();
        getPlayerInformation();

        while (true) {
            switchScreen(ScreenName.MainScreen.letter);
        }
    }

    /**
     * Play game.
     * When the user choose Game board screen
     * then the game start from here
     * and display the game board
     */
    public void playGame() {
//        DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), Constant.MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), player);
        System.out.println(mineSweeperBoard.toString());
        getInputPosition();
    }

    /**
     * Gets input position.
     * Asking player to enter row and column number
     * then validate the input within the range of the board
     */
    public void getInputPosition() {

        int row = 0;
        int column = 0;

        try {
            // Ask player for row number
            DisplayConsoleView.displayAskUserRowNumber();
            row = keyboard.nextInt();

            // Ask player for column number
            DisplayConsoleView.displayAskUserColumnNumber();
            column = keyboard.nextInt();

        } catch (Exception ex) {
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidInput();
            getInputPosition();
        }

        processMove(row, column);
    }

    private void processMove(int row, int column) {

        MineSweeperState mineSweeperState = mineSweeperBoard.gameMove(row, column);

        if (mineSweeperState == MineSweeperState.InvalidPosition) {
            DisplayConsoleView.displayInvalidPosition(Constant.GRID_SIZE);
            keyboard.nextLine();
            getInputPosition();
        } else if (mineSweeperState == MineSweeperState.WonGame ||
                mineSweeperState == MineSweeperState.LostGame ||
                mineSweeperState == MineSweeperState.MineCell) {
            System.out.println(mineSweeperBoard.toString());
            goToLeaderboard();
        } else if (mineSweeperState == MineSweeperState.ContinuePlaying ||
                mineSweeperState == MineSweeperState.RevealedNeighbours) {
            System.out.println(mineSweeperBoard.toString());
            getInputPosition();
        }

//        /* Check if the values with the range of the board
//         * if they are, the cell gets revealed
//         * if not, asks for input once again
//         */
//        if (mineSweeperBoard.isInputPositionValid(row, column)) {
//            /*
//             * Check if cell is not revealed to reveal it
//             * */
//            if (mineSweeperBoard.checkUnrevealedCell(row, column, player)) {
//
//                if (mineSweeperBoard.checkWin()) {
//                    DBOperations.insertPlayer(player);
//                    DisplayConsoleView
//                            .displayMineSweeperBoard(mineSweeperBoard.getCells(),
//                                    Constant.MINE_COUNT,
//                                    mineSweeperBoard.getRevealedCellCount(),
//                                    player);
//                    DisplayConsoleView.wonGame();
//                    pressEnterToContinue();
//
//                    switchScreen(ScreenName.LeaderboardScreen);
//                    return;
//                }
//
//                if (mineSweeperBoard.checkMineCell(row, column)) {
//                    DBOperations.insertPlayer(player);
//                    DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), Constant.MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), player);
//                    DisplayConsoleView.lostGame();
//                    mineSweeperBoard.initMineSweeperGridBoard();
//                    pressEnterToContinue();
//                    player.setScore(0);
//                    switchScreen(ScreenName.LeaderboardScreen);
//                } else {
//                    player.setScore(player.getScore() + Constant.POINTS_VALUE);
//                }
//            } else {
//                mineSweeperBoard.checkRevealedCell(row, column, player);
//            }
//
//            playGame();
//
//        }
    }

    private void goToLeaderboard() {
        switchScreen(ScreenName.LeaderboardScreen.letter);
    }

    private void pressEnterToContinue() {
        System.out.print(TextConstant.PRESS_ENTER);
        try {
            System.in.read();
        } catch (Exception e) {
        }
    }

    /**
     * Switch screen.
     * This method filters the screen and display
     * the one that player chose.
     *
     * @param userInputOption the screen name
     */
    public ScreenName switchScreen(String userInputOption) {

        ScreenName screenName = ScreenName.valueOfLabel(userInputOption);
        if (currentScreen == screenName)
            return currentScreen;

        if (screenName == ScreenName.MainScreen) {
            return displaySwitchScreen(screenName);
        } else {
            return handleSwitchScreen(screenName);
        }
    }

    public ScreenName handleSwitchScreen(ScreenName screenName) {
        if (currentScreen.subScreen.contains(screenName.letter.toLowerCase())) {
            return displaySwitchScreen(screenName);
        }
        return displaySwitchScreen(ScreenName.InvalidScreen);
    }

    private ScreenName displaySwitchScreen(ScreenName screenName) {
        currentScreen = screenName;
        return switch (screenName) {
            case MainScreen -> {
                showMainScreen();
                yield ScreenName.MainScreen;
            }
            case HelpScreen -> {
                showHelpScreen();
                yield ScreenName.HelpScreen;
            }
            case RulesScreen -> {
                showRulesScreen();
                yield ScreenName.RulesScreen;
            }
            case MineSweeperBoard -> {
                showMineSweeperBoard();
                yield ScreenName.MineSweeperBoard;
            }
            case LeaderboardScreen -> {
                showLeaderBoardScreen();
                yield ScreenName.LeaderboardScreen;
            }
            case SearchLeaderBoardScreen -> {
                showSearchLeaderBoardScreen();
                yield ScreenName.SearchLeaderBoardScreen;
            }
            case InvalidScreen -> {
                showInvalidCommandScreen();
                yield ScreenName.InvalidScreen;
            }
            case Quit -> {
                showQuitGame();
                yield ScreenName.Quit;
            }
        };
    }

    private void showMainScreen() {
        DisplayConsoleView.displayMainScreen(player);
        getUserInputAndSwitchScreen();
    }

    private void showMineSweeperBoard() {
        DisplayConsoleView.displayMineSweeperBoardTitle();
        playGame();
    }

    private void showHelpScreen() {
        DisplayConsoleView.displayHelpScreen();
        getUserInputAndSwitchScreen();
    }

    private void showRulesScreen() {
        DisplayConsoleView.displayRulesScreen();
        getUserInputAndSwitchScreen();
    }

    private void showLeaderBoardScreen() {
        List<Player> players = DBOperations.getHighPlayersScores();
        DisplayConsoleView.displayLeaderBoard(players);
        getUserInputAndSwitchScreen();
    }

    private void showSearchLeaderBoardScreen() {
        DisplayConsoleView.displayAskUserSearchInput();
        String name = getUserSearch();
        if (name != null && !name.isEmpty() && !name.isBlank()) {
            ArrayList<Player> players = DBOperations.SearchPlayerScore(name);
            DisplayConsoleView.displayLeaderBoardSearch(players);
            DBOperations.SearchPlayerScore(getUserSearch());
            getUserInputAndSwitchScreen();
        }
    }

    private void showInvalidCommandScreen() {
        DisplayConsoleView.displayInvalidCommand();
        DisplayConsoleView.displayAskUserEnterOption();
        getUserInputAndSwitchScreen();
    }

    private void showQuitGame() {
        DisplayConsoleView.displayQuitMessage();
        System.exit(0);
    }

    public String getUserSearch() {
        String input = keyboard.next();
        return input;
    }

    private void getUserInputAndSwitchScreen() {
        try {
            String input = keyboard.next();
            input = input.toLowerCase().charAt(0) + "";
            switchScreen(input);
        } catch (Exception ex) {
            handleUserInputAndSwitchScreenException();
        }
    }

    private void handleUserInputAndSwitchScreenException() {
        keyboard.nextLine();
        DisplayConsoleView.displayInvalidCommand();
        DisplayConsoleView.displayAskUserEnterOption();
        getUserInputAndSwitchScreen();
    }

    /**
     * Gets player information.
     * Get the input information from the player
     * If the input is empty then generate a name
     */
    public void getPlayerInformation() {
        String playerName = keyboard.nextLine();
        if (playerName == null || playerName.isEmpty() || playerName.isBlank()) {
            generateDefaultPlayerName();
        }
        player.setName(playerName);
    }

    private void generateDefaultPlayerName() {
        Random random = new Random();
        player.setName(TextConstant.DEFAULT_PLAYER_NAME + random.nextInt(Constant.RANDOM_PLAYER_NUMBER_RANGE));
    }
}

