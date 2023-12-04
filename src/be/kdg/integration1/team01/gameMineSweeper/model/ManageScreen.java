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
    protected Player player;

    /**
     * Instantiates a new Screen board - constructor.
     */
    public ManageScreen() {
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
        DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), Constant.MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), player);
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

        gameMove(row, column);
    }

    private void gameMove(int row, int column) {
        /* Check if the values with the range of the board
         * if they are, the cell gets revealed
         * if not, asks for input once again
         */
        if (mineSweeperBoard.isInputPositionValid(row, column)) {
            /*
             * Check if cell is not revealed to reveal it
             * */
            if (mineSweeperBoard.checkUnrevealedCell(row, column, player)) {

                if (mineSweeperBoard.checkWin()) {
                    DBOperations.insertPlayer(player);
                    DisplayConsoleView
                            .displayMineSweeperBoard(mineSweeperBoard.getCells(),
                                    Constant.MINE_COUNT,
                                    mineSweeperBoard.getRevealedCellCount(),
                                    player);
                    DisplayConsoleView.wonGame();
                    pressEnterToContinue();

                    switchScreen(ScreenName.LeaderboardScreen);
                    return;
                }

                if (mineSweeperBoard.checkMineCell(row, column)) {
                    DBOperations.insertPlayer(player);
                    DisplayConsoleView.displayMineSweeperBoard(mineSweeperBoard.getCells(), Constant.MINE_COUNT, mineSweeperBoard.getRevealedCellCount(), player);
                    DisplayConsoleView.lostGame();
                    mineSweeperBoard.initMineSweeperGridBoard();
                    pressEnterToContinue();
                    player.setScore(0);
                    switchScreen(ScreenName.LeaderboardScreen);
                } else {
                    player.setScore(player.getScore() + Constant.POINTS_VALUE);
                }
            } else {
                mineSweeperBoard.checkRevealedCell(row, column, player);
            }

            playGame();

        } else {
            DisplayConsoleView.displayInvalidPosition(Constant.GRID_SIZE);
            keyboard.nextLine();
            getInputPosition();
        }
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
     * @param screenName the screen name
     */
    public void switchScreen(ScreenName screenName) {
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
                if (name != null && !name.isEmpty() && !name.isBlank()) {
                    ArrayList<Player> players = DBOperations.SearchPlayerScore(name);
                    DisplayConsoleView.displayLeaderBoardSearch(players);
//                    DBOperations.SearchPlayerScore(getUserSearch());
                    getUserInputSearchScreenBack();
                }

            }
            case MainScreenNotFound -> {
                DisplayConsoleView.displayInvalidCommand();
                DisplayConsoleView.displayMainScreenOptions();
                getUserInputAndSwitchMainScreen();
            }
            case LeaderBoardScreenNotFount -> {
                DisplayConsoleView.displayInvalidCommand();
                DisplayConsoleView.displayLeaderBoardOptions();
                getUserInputSearchScreenBack();
            }
            case ScreenLeaderBoardSearchNotFound -> {
                DisplayConsoleView.displayInvalidCommand();
                DisplayConsoleView.displayLeaderBoardSearchOptions();
                getUserInputSearchScreenBack();
            }
            case EmptyScreen -> {
                DisplayConsoleView.displayInvalidCommand();
                DisplayConsoleView.displayCommonSubScreenOptions();
                getUserInputAndSwitchScreen();
            }
            case Exit -> System.exit(0);
            default -> DisplayConsoleView.displayInvalidCommand();
        }
    }

    public String getUserSearch() {
        String input = keyboard.next();
        return input;
    }

    private void getUserInputSearchScreenBack() {
        try {
            int input = keyboard.nextInt();
            ScreenName screenName = convertLeaderBoardSearchScreenNumberToName(input);
            switchScreen(screenName);
        } catch (Exception ex) {
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidCommand();
            DisplayConsoleView.displayAskUserEnterOption();
            getUserInputSearchScreenBack();
        }

    }

    private void getUserInputSearchScreen() {
        try {
            int input = keyboard.nextInt();
            ScreenName screenName = convertLeaderBoardScreenNumberToName(input);
            switchScreen(screenName);
        } catch (Exception ex) {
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
        } catch (Exception ex) {
            keyboard.nextLine();
            DisplayConsoleView.displayInvalidCommand();
            DisplayConsoleView.displayAskUserEnterOption();
            getUserInputAndSwitchScreen();
        }
    }

    public void getUserInputAndSwitchMainScreen() {
        try {
            int input = keyboard.nextInt();
            ScreenName screenName = convertMainScreenNumberToName(input);
            switchScreen(screenName);
        } catch (Exception ex) {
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
            default -> ScreenName.MainScreenNotFound;
        };
    }

    private ScreenName convertScreenNumberToName(int userInput) {
        return switch (userInput) {
            case 1 -> ScreenName.MainScreen;
            case 0 -> ScreenName.Exit;
            default -> ScreenName.EmptyScreen;
        };
    }

    private ScreenName convertLeaderBoardScreenNumberToName(int userInput) {
        return switch (userInput) {
            case 1 -> ScreenName.MainScreen;
            case 2 -> ScreenName.SearchLeaderBoardScreen;
            case 0 -> ScreenName.Exit;
            default -> ScreenName.LeaderBoardScreenNotFount;
        };
    }

    private ScreenName convertLeaderBoardSearchScreenNumberToName(int userInput) {
        return switch (userInput) {
            case 1 -> ScreenName.MainScreen;
            case 2 -> ScreenName.SearchLeaderBoardScreen;
            case 3 -> ScreenName.LeaderboardScreen;
            case 0 -> ScreenName.Exit;
            default -> ScreenName.ScreenLeaderBoardSearchNotFound;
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
            playerName = TextConstant.DEFAULT_PLAYER_NAME + random.nextInt(Constant.RANDOM_PLAYER_NUMBER_RANGE);
        }
        player.setName(playerName);
    }
}

