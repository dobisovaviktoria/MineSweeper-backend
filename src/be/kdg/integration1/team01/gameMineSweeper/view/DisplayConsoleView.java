package be.kdg.integration1.team01.gameMineSweeper.view;

import be.kdg.integration1.team01.gameMineSweeper.model.Cell;
import be.kdg.integration1.team01.gameMineSweeper.model.IntBoard;
import be.kdg.integration1.team01.gameMineSweeper.model.IntPlayer;
import be.kdg.integration1.team01.gameMineSweeper.model.Utility;

import java.util.ArrayList;
import java.util.List;

public final class DisplayConsoleView {

    public static void displayWelcomeScreen() {
        System.out.println("Team 1 is developing mine sweeper ASCII game.\n" +
                "A minesweeper is a small warship designed to remove \n" +
                "or detonate naval mines. Using various mechanisms \n" +
                "intended to counter the threat posed by naval mines, \n" +
                "minesweepers keep waterways clear for safe shipping.");

        System.out.println();
        displayWelcomeScreenOptions();
    }

    public static void displayWelcomeScreenOptions() {
        System.out.println(TextConstant.OPTIONS);
        System.out.println(TextConstant.LOGIN_OPTION);
        System.out.println(TextConstant.REGISTER_OPTION);
        System.out.println(TextConstant.ALL_PLAYERS_OPTION);
        System.out.println(TextConstant.QUIT_OPTION);

        displayAskUserEnterOption();
    }

    public static void displayLoginScreen() {
        displayScreenTitle(TextConstant.LOGIN_SCREEN_TITLE);
    }

    public static void displayEnterFirstName() {
        System.out.println(TextConstant.ENTER_FIRST_NAME);
    }

    public static void displayPlayerExists() {
        System.out.println(TextConstant.PLAYER_EXISTS);
    }

    public static void displayPlayerNotExists() {
        System.out.println(TextConstant.PLAYER_NOT_EXISTS);
    }

    public static void displayEnterLastName() {
        System.out.println(TextConstant.ENTER_LAST_NAME);
    }

    public static void displayEnterId() {
        System.out.println(TextConstant.ENTER_ID);
    }

    public static void displayRegisterScreen() {
        displayScreenTitle(TextConstant.REGISTER_SCREEN_TITLE);
    }

    public static void displayAllPlayersScreen(ArrayList<IntPlayer> players) {
        displayScreenTitle(TextConstant.ALL_PLAYERS_SCREEN_TITLE);
        System.out.printf("%-4s %s\n", "ID", "Name");
        for (IntPlayer player : players) {
            System.out.printf("%-4s %s\n", player.getId(), player.getFullName());
        }
        System.out.println();
    }

    public static void displayAskUserSearchInput() {
        displayScreenTitle(TextConstant.LEADERBOARD_SEARCH_TITLE);
        System.out.println(TextConstant.ENTER_NAME_LEADERBOARD);
    }

    public static void displayLeaderBoardSearch(ArrayList<IntPlayer> intPlayers) {
        displayScreenTitle(TextConstant.LEADERBOARD_SEARCH_SCREEN_TITLE);
        if (intPlayers != null && !intPlayers.isEmpty()) {
            boolean name = true;
            for (IntPlayer intPlayerName : intPlayers) {
                if (name) {
                    System.out.println(TextConstant.LEADERBOARD_SEARCH_NAME_TEXT + intPlayerName.getFullName());
                    name = false;
                }

            }
            System.out.printf("%-6s | %-20s | %-6s\n", "Score", "Time", "Board Dimension");

            for (IntPlayer intPlayer : intPlayers) {
                System.out.printf("%-6s | %-20s | %-6s\n",
                        intPlayer.getIntBoard().getScore(),
                        intPlayer.getIntBoard().getCreatedAt(),
                        intPlayer.getIntBoard().getRowCount() * intPlayer.getIntBoard().getColumnCount()
                );
            }
        } else {
            displayNoPlayers();
        }

        System.out.println();
        displayLeaderBoardSearchOptions();
    }

    public static void displayLeaderBoardSearchOptions() {
        System.out.println(TextConstant.OPTIONS);
        System.out.println(TextConstant.MAIN_PAGE_OPTION);
        System.out.println(TextConstant.LEADERBOARD_PAGE_OPTION);
        System.out.println(TextConstant.QUIT_OPTION);

        displayAskUserEnterOption();
    }

    public static void displayLeaderBoard(List<IntPlayer> intPlayers) {
        displayScreenTitle(TextConstant.LEADERBOARD_SCREEN_TITLE);

        if (intPlayers != null && !intPlayers.isEmpty()) {
            System.out.printf("%-30s | %-6s | %-20s | %-6s\n", "Name", "Score", "Time", "Board Dimension");

            for (IntPlayer intPlayer : intPlayers) {
                System.out.printf("%-30s | %-6s | %-20s | %-6s\n",
                        intPlayer.getFullName(),
                        intPlayer.getIntBoard().getScore(),
                        intPlayer.getIntBoard().getCreatedAt(),
                        intPlayer.getIntBoard().getRowCount() * intPlayer.getIntBoard().getColumnCount()
                );
            }
        } else {
            displayNoPlayers();
        }

        System.out.println();
        displayLeaderBoardOptions();
    }

    public static void displayLeaderBoardOptions() {
        System.out.println(TextConstant.OPTIONS);
        System.out.println(TextConstant.MAIN_PAGE_OPTION);
        System.out.println(TextConstant.LEADERBOARD_SEARCH_OPTION);
        System.out.println(TextConstant.QUIT_OPTION);

        displayAskUserEnterOption();
    }

    public static void displayMainScreen(IntPlayer intPlayer) {
        displayScreenTitle(TextConstant.MAIN_SCREEN_TITLE, intPlayer.getFullName(), intPlayer.getId());

        System.out.println("Team 1 is developing mine sweeper ASCII game.\n" +
                "A minesweeper is a small warship designed to remove \n" +
                "or detonate naval mines. Using various mechanisms \n" +
                "intended to counter the threat posed by naval mines, \n" +
                "minesweepers keep waterways clear for safe shipping.");

        System.out.println();
        displayMainScreenOptions();
    }

    public static void displayMainScreenOptions() {
        System.out.println(TextConstant.OPTIONS);
        System.out.println(TextConstant.RULES_PAGE_OPTION);
        System.out.println(TextConstant.HELP_PAGE_OPTION);
        System.out.println(TextConstant.LEADERBOARD_PAGE_OPTION);
        System.out.println(TextConstant.GAME_BOARD_PAGE_OPTION);
        System.out.println(TextConstant.LOAD_GAME);
        System.out.println(TextConstant.QUIT_OPTION);

        displayAskUserEnterOption();
    }

    public static void displayLoadScreen(IntBoard intBoard, IntPlayer intPlayer) {
        if (intBoard == null) {
            System.out.println(TextConstant.LOAD_SCREEN_TITLE);
            System.out.println(TextConstant.NO_PREVIOUS_GAME);
        } else {
            System.out.println(TextConstant.LOAD_SCREEN_TITLE);
            System.out.println(TextConstant.YOUR_BOARD_ID + intBoard.getId());
            System.out.println(TextConstant.YOUR_BOARD_DIMENSION + intBoard.getRowCount() * intBoard.getColumnCount());
            ;
            System.out.println(TextConstant.YOUR_LEVEL + intBoard.getLevel());
            System.out.println(TextConstant.YOUR_SCORE + intBoard.getScore());
        }
        System.out.println();
        displayCommonSubScreenOptions();
    }

    public static void displayHelpScreen() {
        displayScreenTitle(TextConstant.HELP_SCREEN_TITLE);

        System.out.println("1. Start by entering column number and row number on a square.\n" +
                "2. If the square is safe, a number will be revealed, indicating how many mines \n" +
                "are adjacent to it.\n" +
                "3. If the square contains a mine, the game is over and you lose.\n" +
                "4. You can use the numbers to deduce where other mines are located.\n" +
                "5. If you are unsure about whether a square is safe or contains a mine, you \n" +
                "can enter \"y\" after choosing row and column to flag it as a potential mine.\n" +
                "Otherwise press enter.\n" +
                "6. Once you have flagged all of the potential mines, you can start opening \n" +
                "the remaining squares.\n" +
                "7. If you open all of the safe squares and avoid detonating any mines, you \n" +
                "win the game.");

        System.out.println();
        displayCommonSubScreenOptions();
    }

    public static void displayCommonSubScreenOptions() {
        System.out.println(TextConstant.OPTIONS);
        System.out.println(TextConstant.MAIN_PAGE_OPTION);
        System.out.println(TextConstant.QUIT_OPTION);

        displayAskUserEnterOption();
    }

    public static void displayRulesScreen() {
        displayScreenTitle(TextConstant.RULES_SCREEN_TITLE);

        System.out.println("1. Start by entering column number and row number on a square.\n" +
                "2. If the square is safe, a number will be revealed, indicating how many mines \n" +
                "are adjacent to it.\n" +
                "3. If the square contains a mine, the game is over and you lose.\n" +
                "4. You can use the numbers to deduce where other mines are located.\n" +
                "5. If you are unsure about whether a square is safe or contains a mine, you \n" +
                "can enter \"y\" after choosing row and column to flag it as a potential mine.\n" +
                "Otherwise press enter.\n" +
                "6. Once you have flagged all of the potential mines, you can start opening \n" +
                "the remaining squares.\n" +
                "7. If you open all of the safe squares and avoid detonating any mines, you \n" +
                "win the game.");

        System.out.println();
        displayCommonSubScreenOptions();
    }

    public static void displayMineSweeperBoardTitle() {
        displayScreenTitle(TextConstant.MINESWEEPER_GAME_BOARD_SCREEN_TITLE);
    }

    public static void displayScreenTitle(String title) {
        displayScreenTitle(title, "");
    }

    public static void displayScreenTitle(String title, String playerName) {
        System.out.println();
        System.out.printf("%s %s\n", title, playerName);
        System.out.println();
    }

    public static void displayScreenTitle(String title, String playerName, int id) {
        System.out.println();
        System.out.printf("%s %s | ID: %s\n", title, playerName, id);
        System.out.println();
    }

    public static void displayAskUserEnterOption() {
        System.out.println();
        System.out.println(TextConstant.ENTER_NUMBER_OF_OPTION);
    }

    public static void displayBanner(String banner) {
        System.out.println(banner);
    }

    public static void displayInvalidCommand() {
        System.out.println(TextConstant.INVALID_COMMAND);
        System.out.println();
    }

    public static void displayInvalidPosition(int gridSize) {
        System.out.println();
        System.out.printf(TextConstant.INVALID_ROW_COLUMN_NUMBER, gridSize);
        System.out.println();
    }

    public static void displayMineSweeperBoard(Cell[][] cells, int mineCount, int revealCount, IntPlayer intPlayer) {

        /*
         * Get grid size from cells.length
         * */
        int gridSize = cells.length;

        /*
         * Print numbers at the top
         * */
        System.out.print(Utility.padRight("", 4, " "));
        for (int number = 0; number < gridSize; number++) {
            System.out.printf(Utility.padRight((number + 1) + "", 5, " "));
        }
        System.out.println();

        /*
         * Print cells value
         * */
        for (int row = 0; row < gridSize; row++) {
            System.out.printf(Utility.padRight((row + 1) + "", 3, " "));
            for (int column = 0; column < gridSize; column++) {
                System.out.printf(Utility.padRight(cells[row][column].toString(), 5, " "));
            }
            System.out.println();
        }

        for (int i = 0; i < gridSize; i++) {
            System.out.printf("%-7s", "-");
        }

        System.out.println();

        displayMineAndRevealCount(mineCount, revealCount, gridSize * gridSize);

        displayScore(intPlayer);

        for (int i = 0; i < gridSize; i++) {
            System.out.printf("%-5s", "-");
        }

        System.out.println();
    }

    public static void displayAskUserRowNumber() {
        System.out.println(TextConstant.ENTER_ROW_NUMBER);
    }

    public static void displayAskUserColumnNumber() {
        System.out.println(TextConstant.ENTER_COLUMN_NUMBER);
    }

    public static void displayMineAndRevealCount(int mineCount, int revealCount, int gridSize) {
        System.out.printf(TextConstant.MINE_AND_REVEAL_COUNT, mineCount, revealCount, gridSize);
    }

    public static void displayScore(IntPlayer intPlayer) {
        int score = intPlayer.getIntBoards().isEmpty() ? 0 : intPlayer.getIntBoards().getFirst().getScore();
        System.out.printf(TextConstant.SCORE, score);
    }

    public static void displayNoPlayers() {
        System.out.println(TextConstant.NO_PLAYERS);
    }

    public static void lostGame() {
        System.out.println(TextConstant.LOST_GAME);
    }

    public static void wonGame() {
        System.out.println(TextConstant.WON_GAME);
    }

    public static void displayInvalidInput() {
        System.out.println(TextConstant.INVALID_INPUT);
        System.out.println();
    }

    public static void displayQuitMessage() {
        System.out.println(TextConstant.QUIT_GAME);
    }

    public static void displayBanner() {
        System.out.println(TextConstant.BANNER);
    }

    public static void displayPauseGame() {
        System.out.println(TextConstant.PAUSE_GAME);
    }
}

