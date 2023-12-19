package be.kdg.integration1.team01.gameMineSweeper.view;

import be.kdg.integration1.team01.gameMineSweeper.model.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * The type Screen board.
 */
public class ScreenManager {
    private final Scanner keyboard;
    private final MineSweeperBoard mineSweeperBoard;
    protected IntPlayer intPlayer;
    private ScreenName currentScreen;
    private final String startScreen = ScreenName.WelcomeScreen.letter;
    private long startTime;
    private long endTime;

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
        DBOperations.configDatabase();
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
        startTime = Utility.getCurrentTime();
        handleMineSweeperBoard();
    }

    private void handleMineSweeperBoard() {
        showMineSweeperView();
        getInputPosition();
    }

    private void showMineSweeperView() {
        System.out.println(mineSweeperBoard.toString());
        DisplayConsoleView
                .displayMineAndRevealCount(Constant.MINE_COUNT,
                        mineSweeperBoard.getRevealedCellCount(),
                        Constant.GRID_SIZE * Constant.GRID_SIZE);
        DisplayConsoleView.displayScore(intPlayer);
    }

    private IntBoard insertBoard(IntBoard intBoard) {
        return DBOperations.insertBoard(intBoard);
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
            DisplayConsoleView.displayPauseSaveGame();

            // Ask intPlayer for row number
            DisplayConsoleView.displayAskUserRowNumber();
            row = keyboard.next();

            if (handleSavePauseAction(row)) return;

            // Ask intPlayer for column number
            DisplayConsoleView.displayAskUserColumnNumber();
            column = keyboard.next();

            if (handleSavePauseAction(column)) return;

            processMove(Integer.parseInt(row), Integer.parseInt(column));
        } catch (Exception ex) {
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidInput();
            getInputPosition();
        }
    }

    private boolean handleSavePauseAction(String input) {
        if (TextConstant.PAUSE_GAME_LETTER.equalsIgnoreCase(input) && currentScreen == ScreenName.MineSweeperBoard) {
            pauseGame();
            return true;
        } else if (TextConstant.SAVE_GAME_LETTER.equalsIgnoreCase(input) && currentScreen == ScreenName.MineSweeperBoard) {
            saveGame(true);
            return true;
        }
        return false;
    }

    private void pauseGame() {
        goToMainScreen();
    }

    private void saveGame(boolean canSwitchScreens) {
        // Calc running time
        endTime = Utility.getCurrentTime();
        int runningTime = Utility.getRunningTimeInSeconds(startTime, endTime);

        // Insert board if id = -1, means it is not inserted
        if (intPlayer.getIntBoard().getId() == -1) {
            // Set board player id
            intPlayer.getIntBoard().setPlayerId(intPlayer.getId());
            intPlayer.getIntBoard().setRowCount(Constant.GRID_SIZE);
            intPlayer.getIntBoard().setColumnCount(Constant.GRID_SIZE);
            IntBoard intBoard = insertBoard(intPlayer.getIntBoard());
            intPlayer.setIntBoard(intBoard);
            insertSquares();
        }

        insertSquares();

        // Update Score
        DBOperations.updateBoardScore(intPlayer.getIntBoard());

        // Insert Duration
        IntGameDuration gameDuration = new IntGameDuration();
        gameDuration.setDuration(runningTime);
        gameDuration.setBoardId(intPlayer.getIntBoard().getId());
        IntGameDuration intGameDuration = insertDuration(gameDuration);
        intPlayer.getIntBoard().setIntGameDuration(intGameDuration);

        if (canSwitchScreens == true) {
            goToMainScreen();
        }
    }

    private void insertSquares() {
        DBOperations.deleteSquares(intPlayer.getIntBoard().getId());
        ArrayList<IntSquare> intSquares = Utility.cellsToSquares(mineSweeperBoard.getCells());
        intPlayer.getIntBoard().setIntSquares(intSquares);
        DBOperations.insertSquares(intPlayer.getIntBoard().getId(), intPlayer.getIntBoard().getIntSquares());
    }

    private void loadGame(){
        IntBoard board = DBOperations.retrieveBoard(intPlayer.getId());
        if (board == null){
            System.out.println(TextConstant.NO_PREVIOUS_GAME);
            goToMainScreen();
            return;
        }
        ArrayList<IntSquare> intSquares = DBOperations.retrieveSquares(board.getId());
        board.setIntSquares(intSquares);
        Cell[][] cells = Utility.squaresToCells(intSquares);
        mineSweeperBoard.setCells(cells);
        mineSweeperBoard.countRevealedCells();
        intPlayer.setIntBoard(board);
        if (mineSweeperBoard.isWon()){
            System.out.println(TextConstant.FINISHED_GAME);
            showMineSweeperView();
            mineSweeperBoard.initMineSweeperGridBoard();
            goToLeaderboard();
            return;
        }
    }

    private void goToMainScreen() {
        switchScreen(ScreenName.MainScreen.letter);
    }

    private IntGameDuration insertDuration(IntGameDuration gameDuration) {
        return DBOperations.insertDuration(gameDuration);
    }

    private void processMove(int row, int column) {

        MineSweeperState mineSweeperState = mineSweeperBoard.gameMove(row, column);

        if (mineSweeperState == MineSweeperState.InvalidPosition) {
            DisplayConsoleView.displayInvalidPosition(Constant.GRID_SIZE);
            keyboard.nextLine();
            getInputPosition();
        } else if (mineSweeperState == MineSweeperState.WonGame
        ) {
            showMineSweeperView();
            DisplayConsoleView.wonGame();
            saveGame(false);
            intPlayer.setIntBoard(null);
            mineSweeperBoard.initMineSweeperGridBoard();
            goToLeaderboard();
        } else if (mineSweeperState == MineSweeperState.LostGame ||
                mineSweeperState == MineSweeperState.MineCell) {
            showMineSweeperView();
            DisplayConsoleView.lostGame();
            saveGame(false);
            intPlayer.setIntBoard(null);
            mineSweeperBoard.initMineSweeperGridBoard();
            goToLeaderboard();
        } else if (mineSweeperState == MineSweeperState.ContinuePlaying ||
                mineSweeperState == MineSweeperState.RevealedNeighbours) {
            intPlayer.getIntBoard().setScore(mineSweeperBoard.getRevealedCellCount() * Constant.POINTS_VALUE);
            handleMineSweeperBoard();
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
        if (screenName != ScreenName.InvalidScreen) {
            currentScreen = screenName;
        }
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
        loadGame();
        DisplayConsoleView.displayLoadScreen(intPlayer);
        //getUserInputAndSwitchScreen();
        switchScreen(ScreenName.MineSweeperBoard.letter);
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
            ex.printStackTrace();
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
            goToMainScreen();
        }
    }

    private void insertPlayerInformation(String firstName, String lastName) {
        intPlayer = DBOperations.insertPlayer(firstName, lastName);
        if (intPlayer == null) {
            DisplayConsoleView.displayPlayerExists();
            DisplayConsoleView.displayWelcomeScreenOptions();
            getUserInputAndSwitchScreen();
        } else {
            goToMainScreen();
        }
    }
}

