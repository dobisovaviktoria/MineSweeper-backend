package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * The type Screen board.
 */
public class ManageScreen {
    private final Scanner keyboard;
    private final MineSweeperBoard mineSweeperBoard;
    public static final int GRID_SIZE = 9;
    public static final int MINE_COUNT = 10;
    public static final int POINTS_VALUE = 5;
    protected Player player;

    /**
     * Instantiates a new Screen board - constructor.
     */
    public ManageScreen() {
        keyboard = new Scanner(System.in);
        mineSweeperBoard = new MineSweeperBoard(GRID_SIZE, MINE_COUNT);
        player = new Player();
        player.setBoard_dimension((GRID_SIZE*GRID_SIZE) + "");
    }

    /**
     * Start.
     * The screens of the game are starting from here
     */
    public void start() {
        DisplayConsoleView.displayAskPlayerInformation();
        getPlayerInformation();

        while (true) {
            switchScreen(ScreenName.MainScreen);
        }
    }

    /**
     * Play game.
     * When the user choose Game board screen
     * then the game start from here
     * and display the game board
     */
    public void playGame() {
        DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), player);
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

        }catch (Exception ex){
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidInput();
            getInputPosition();
        }

        /* Check if the values with the range of the board
        * if they are, the cell gets revealed
        * if not, asks for input once again
         */
        if (mineSweeperBoard.isInputPositionValid(row, column)) {
            /*
            * Check if cell is not revealed to reveal it
            * and the neighbours must be ZERO
            * ZERO neighbour means EMPTY cell
            * */
            if (!mineSweeperBoard.isCellRevealed(positionToListIndex(row), positionToListIndex(column)) &&
                    mineSweeperBoard.getCellNeighbours(positionToListIndex(row), positionToListIndex(column)) != 0){

                mineSweeperBoard.revealCell(positionToListIndex(row), positionToListIndex(column));
                mineSweeperBoard.increaseRevealedCellCount();

                if (mineSweeperBoard.isWon()){
                    DBOperations.insertPlayer(player);
                    mineSweeperBoard.revealAllCells();
                    DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), player);
                    DisplayConsoleView.wonGame();
                    System.out.print(TextConstant.PRESS_ENTER);
                    try {
                        System.in.read();
                    } catch (Exception e) { }
                    switchScreen(ScreenName.LeaderboardScreen);
                    return;
                }

                if (mineSweeperBoard.isCellMine(positionToListIndex(row), positionToListIndex(column))){
                    mineSweeperBoard.revealAllCells();
                    DBOperations.insertPlayer(player);
                    DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), player);
                    DisplayConsoleView.lostGame();
                    System.out.print(TextConstant.PRESS_ENTER);
                    try {
                        System.in.read();
                    } catch (Exception e) { }
                    mineSweeperBoard.initMineSweeperGridBoard();
                    player.setScore(0);
                    switchScreen(ScreenName.LeaderboardScreen);
                }
                else{
                    player.setScore(player.getScore()+POINTS_VALUE);
                }
            } else if (!mineSweeperBoard.isCellRevealed(positionToListIndex(row), positionToListIndex(column)) &&
                    mineSweeperBoard.getCellNeighbours(positionToListIndex(row), positionToListIndex(column)) == 0) {
                mineSweeperBoard.revealAllNeighbours(positionToListIndex(row), positionToListIndex(column), player);
            }
            playGame();
        } else {
            DisplayConsoleView.displayInvalidPosition(GRID_SIZE);
            keyboard.nextLine();
            getInputPosition();
        }
    }

    /**
     * Switch screen.
     * This method filters the screen and display
     * the one that player chose.
     *
     * @param screenName the screen name
     */
    public void switchScreen(ScreenName screenName) {
        ScreenName tempScreenName;
        switch (screenName) {
            case MainScreen -> {
                DisplayConsoleView.displayMainScreen(player);
                getUserInputAndSwitchMainScreen();
            }
            case HelpScreen -> {
                DisplayConsoleView.displayHelpScreen();
                getUserInputAndSwitchScreen();
            }
            case RulesScreen -> {
                DisplayConsoleView.displayRulesScreen();
                getUserInputAndSwitchScreen();
            }
            case MineSweeperBoard -> {
                DisplayConsoleView.displayMineSweeperBoardTitle();
                playGame();
            }
            case LeaderboardScreen -> {
                List<Player> players = DBOperations.getHighPlayersScores();
                DisplayConsoleView.displayLeaderBoard(players);
                getUserInputSearchScreen();
            }
            case SearchLeaderBoardScreen -> {
                DisplayConsoleView.displayAskUserSearchInput();
                String name = getUserSearch();
                if(name != null && !name.isEmpty() && !name.isBlank()){
                ArrayList<Player> players = DBOperations.SearchPlayerScore(name);
                    DisplayConsoleView.displayLeaderBoardSearch(players);
//                    DBOperations.SearchPlayerScore(getUserSearch());
                    getUserInputSearchScreenBack();
               }

            }
            case SearchScreen -> {
                DisplayConsoleView.displayAskUserSearchInput();
                getUserSearch();
            }
            case Exit -> System.exit(0);
            default -> DisplayConsoleView.displayInvalidCommand();
        }
    }

    public  String getUserSearch(){
      String input = keyboard.next();
        return input;
    }
    private void getUserInputSearchScreenBack(){
        try {
            int input = keyboard.nextInt();
            ScreenName screenName = convertLeaderBoardScreenNumberToNameBack(input);
            switchScreen(screenName);
        } catch (Exception ex){
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidCommand();
            DisplayConsoleView.displayAskUserEnterOption();
            getUserInputSearchScreenBack();
        }

    }
    private void getUserInputSearchScreen(){
        try {
            int input = keyboard.nextInt();
            ScreenName screenName = convertLeaderBoardScreenNumberToName(input);
            switchScreen(screenName);
        } catch (Exception ex){
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidCommand();
            DisplayConsoleView.displayAskUserEnterOption();
            getUserInputSearchScreen();
        }

    }
    private void getUserInputAndSwitchScreen() {
        try {
            keyboard.nextLine();
            int input = keyboard.nextInt();
            ScreenName screenName = convertScreenNumberToName(input);
            switchScreen(screenName);
        } catch (Exception ex){
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidCommand();
            DisplayConsoleView.displayAskUserEnterOption();
            getUserInputAndSwitchScreen();
        }
    }

    public void getUserInputAndSwitchMainScreen(){
        try {
            int input = keyboard.nextInt();
            ScreenName screenName = convertMainScreenNumberToName(input);
            switchScreen(screenName);
        } catch (Exception ex){
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidCommand();
            DisplayConsoleView.displayAskUserEnterOption();
            getUserInputAndSwitchMainScreen();
        }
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

    private ScreenName convertLeaderBoardScreenNumberToName(int userInput){
        return switch (userInput){
            case 1 -> ScreenName.MainScreen;
            case 2 -> ScreenName.SearchLeaderBoardScreen;
            case 0 -> ScreenName.Exit;
            default -> ScreenName.MainScreen;
        };
    }

    private ScreenName convertLeaderBoardScreenNumberToNameBack(int userInput){
        return switch (userInput){
            case 1 -> ScreenName.MainScreen;
            case 2 -> ScreenName.SearchLeaderBoardScreen;
            case 3 -> ScreenName.LeaderboardScreen;
            case 0 -> ScreenName.Exit;
            default -> ScreenName.MainScreen;
        };
    }


    /**
     * Gets player information.
     * Get the input information from the player
     * If the input is empty then generate a name
     */
    public void getPlayerInformation() {
        String playerName = keyboard.nextLine();
        if (playerName == null || playerName.isEmpty() || playerName.isBlank()) {
            Random random = new Random();
            playerName = TextConstant.DEFAULT_PLAYER_NAME + random.nextInt(1000);
        }
        player.setName(playerName);
    }

    /**
     * Position to list index.
     * List index is starting from 0
     * The player enters row and column starting from 1
     *
     * @return index
     */
    private int positionToListIndex(int value){
        return value - 1;
    }
}

