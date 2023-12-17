package be.kdg.integration1.team01.gameMineSweeper.view;

import be.kdg.integration1.team01.gameMineSweeper.model.*;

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
    protected IntPlayer intPlayer;
    protected IntBoard intBoard;
    private ScreenName currentScreen;
    private final String startScreen = ScreenName.WelcomeScreen.letter;

    /**
     * Instantiates a new Screen board - constructor.
     */
    public ScreenManager() {
        keyboard = new Scanner(System.in);
        mineSweeperBoard = new MineSweeperBoard(Constant.GRID_SIZE, Constant.MINE_COUNT);
        intPlayer = new IntPlayer();
        intPlayer.getIntBoard().setColumnCount(Constant.GRID_SIZE);
        intPlayer.getIntBoard().setRowCount(Constant.GRID_SIZE);
    }

    /**
     * Start.
     * The screens of the game are starting from here
     */
    public void start() {
        DisplayConsoleView.displayBanner();

        while (true) {
            switchScreen(startScreen);
        }
    }

    /**
     * Play game.
     * When the user choose Game board screen
     * then the game start from here
     * and display the game board
     */
    public void playGame() {
        System.out.println(mineSweeperBoard.toString());
        getInputPosition();
    }

    /**
     * Gets input position.
     * Asking intPlayer to enter row and column number
     * then validate the input within the range of the board
     */
    public void getInputPosition() {

        String row;
        String column;

        try {
            DisplayConsoleView.displayPauseGame();

            // Ask intPlayer for row number
            DisplayConsoleView.displayAskUserRowNumber();
            row = keyboard.next();

            if (handlePauseGame(row)) return;

            // Ask intPlayer for column number
            DisplayConsoleView.displayAskUserColumnNumber();
            column = keyboard.next();

            if (handlePauseGame(column)) return;

            processMove(Integer.parseInt(row), Integer.parseInt(column));
        } catch (Exception ex) {
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidInput();
            getInputPosition();
        }
    }

    private boolean handlePauseGame(String input) {
        if (TextConstant.PAUSE_GAME_LETTER.equalsIgnoreCase(input) && currentScreen == ScreenName.MineSweeperBoard) {
            switchScreen(ScreenName.MainScreen.letter);
            return true;
        }
        return false;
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
//            if (mineSweeperBoard.checkUnrevealedCell(row, column, intPlayer)) {
//
//                if (mineSweeperBoard.checkWin()) {
//                    DBOperations.insertPlayer(intPlayer);
//                    DisplayConsoleView
//                            .displayMineSweeperBoard(mineSweeperBoard.getCells(),
//                                    Constant.MINE_COUNT,
//                                    mineSweeperBoard.getRevealedCellCount(),
//                                    intPlayer);
//                    DisplayConsoleView.wonGame();
//                    pressEnterToContinue();
//
//                    switchScreen(ScreenName.LeaderboardScreen);
//                    return;
//                }
//
//                if (mineSweeperBoard.checkMineCell(row, column)) {
//                    DBOperations.insertPlayer(intPlayer);
//                    DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), Constant.MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), intPlayer);
//                    DisplayConsoleView.lostGame();
//                    mineSweeperBoard.initMineSweeperGridBoard();
//                    pressEnterToContinue();
//                    intPlayer.setScore(0);
//                    switchScreen(ScreenName.LeaderboardScreen);
//                } else {
//                    intPlayer.setScore(intPlayer.getScore() + Constant.POINTS_VALUE);
//                }
//            } else {
//                mineSweeperBoard.checkRevealedCell(row, column, intPlayer);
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
     * the one that intPlayer chose.
     *
     * @param userInputOption the screen name
     */
    public ScreenName switchScreen(String userInputOption) {
        ScreenName screenName = ScreenName.valueOfLabel(userInputOption);
        return handleSwitchScreen(screenName);
    }

    public ScreenName handleSwitchScreen(ScreenName screenName) {
        if (currentScreen == null) currentScreen = screenName;
        if (currentScreen.subScreen.contains(screenName.letter.toLowerCase())) {
            return displaySwitchScreen(screenName);
        }
        return displaySwitchScreen(ScreenName.InvalidScreen);
    }

    private ScreenName displaySwitchScreen(ScreenName screenName) {
        currentScreen = screenName;
        return switch (screenName) {
            case WelcomeScreen -> {
                showWelcomeScreen();
                yield ScreenName.WelcomeScreen;
            }
            case LoginScreen -> {
                showLoginScreen();
                yield ScreenName.LoginScreen;
            }
            case RegisterScreen -> {
                showRegisterScreen();
                yield ScreenName.RegisterScreen;
            }
            case AllPlayersScreen -> {
                showAllPlayersScreen();
                yield ScreenName.AllPlayersScreen;
            }
            case LoadSessionScreen -> {
                showLoadScreen();
                yield ScreenName.LoadSessionScreen;
            }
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

    private void showWelcomeScreen() {
        DisplayConsoleView.displayWelcomeScreen();
        getUserInputAndSwitchScreen();
    }

    private void showLoginScreen() {
        DisplayConsoleView.displayLoginScreen();
        getLoginInformation();
    }

    private void showRegisterScreen() {
        DisplayConsoleView.displayRegisterScreen();
        getPlayerInformation();
    }

    private void showAllPlayersScreen() {
        ArrayList<IntPlayer> players = DBOperations.getAllPlayers();
        if (players != null) {
            DisplayConsoleView.displayAllPlayersScreen(players);
        } else {
            DisplayConsoleView.displayNoPlayers();
        }
        DisplayConsoleView.displayWelcomeScreenOptions();
        getUserInputAndSwitchScreen();
    }

    private void showMainScreen() {
        DisplayConsoleView.displayMainScreen(intPlayer);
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
        List<IntPlayer> intPlayers = DBOperations.getHighPlayersScores();
        DisplayConsoleView.displayLeaderBoard(intPlayers);
        getUserInputAndSwitchScreen();
    }

    private void showLoadScreen() {
        DisplayConsoleView.displayLoadScreen(intBoard, intPlayer);
        getUserInputAndSwitchScreen();
    }

    private void showSearchLeaderBoardScreen() {
        DisplayConsoleView.displayAskUserSearchInput();
        String name = getUserSearch();
        if (name != null && !name.isEmpty() && !name.isBlank()) {
            ArrayList<IntPlayer> intPlayers = DBOperations.searchPlayerScore(name);
            DisplayConsoleView.displayLeaderBoardSearch(intPlayers);
            DBOperations.searchPlayerScore(intPlayer.getFullName());
            keyboard.nextLine();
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
     * Gets intPlayer information.
     * Get the input information from the intPlayer
     * If the input is empty then generate a name
     */
    public void getPlayerInformation() {
        keyboard.nextLine();
        DisplayConsoleView.displayEnterFirstName();
        String firstName = keyboard.nextLine();

        DisplayConsoleView.displayEnterLastName();
        String lastName = keyboard.nextLine();

        if (Utility.isValidString(firstName) && Utility.isValidString(lastName))
            insertPlayerInformation(firstName, lastName);
        else
            getPlayerInformation();
    }

    public void getLoginInformation() {
        try {
            keyboard.nextLine();
            DisplayConsoleView.displayEnterFirstName();
            String firstName = keyboard.nextLine();

            DisplayConsoleView.displayEnterId();
            String id = keyboard.next();

            if (Utility.isValidString(firstName))
                verifyPlayerInformation(Integer.parseInt(id), firstName);
            else
                getLoginInformation();
        } catch (Exception ex) {
            DisplayConsoleView.displayInvalidInput();
            getLoginInformation();
        }
    }

    private void verifyPlayerInformation(int id, String firstName) {
        intPlayer = DBOperations.verifyPlayer(id, firstName);
        if (intPlayer == null) {
            DisplayConsoleView.displayPlayerNotExists();
            switchScreen(ScreenName.AllPlayersScreen.letter);
        } else {
            switchScreen(ScreenName.MainScreen.letter);
        }
    }

    private void insertPlayerInformation(String firstName, String lastName) {
        intPlayer = DBOperations.insertPlayer(firstName, lastName);
        if (intPlayer == null) {
            DisplayConsoleView.displayPlayerExists();
            DisplayConsoleView.displayWelcomeScreenOptions();
            getUserInputAndSwitchScreen();
        } else {
            switchScreen(ScreenName.MainScreen.letter);
        }
    }
}

