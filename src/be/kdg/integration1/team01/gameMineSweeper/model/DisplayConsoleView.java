package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.ArrayList;
import java.util.List;

public final class DisplayConsoleView {
    public static void displayAskUserSearchInput() {
        displayScreenTitle(TextConstant.LEADERBOARD_SEARCH_TITLE);
        System.out.println(TextConstant.ENTER_NAME_LEADERBOARD);

    }

    public static void displayLeaderBoardSearch(ArrayList<Player> players) {
        displayScreenTitle(TextConstant.LEADERBOARD_SEARCH_SCREEN_TITLE);
        if (players != null && !players.isEmpty()) {
            boolean name = true;
            for (Player playerName : players) {
                if (name) {
                    System.out.println(TextConstant.LEADERBOARD_SEARCH_NAME_TEXT + playerName.getName());
                    name = false;
                }

            }
            System.out.printf("%-6s | %-20s | %-6s\n", "Score", "Time", "Board Dimension");

            for (Player player : players) {
                System.out.printf("%-6s | %-20s | %-6s\n",
                        player.getScore(),
                        player.getScore_time(),
                        player.getBoard_dimension()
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
        System.out.println(TextConstant.LEADERBOARD_SEARCH_OPTION);
        System.out.println(TextConstant.LEADERBOARD_PAGE_OPTION);
        System.out.println(TextConstant.EXIT_OPTION);

        displayAskUserEnterOption();
    }

    public static void displayLeaderBoard(List<Player> players) {
        displayScreenTitle(TextConstant.LEADERBOARD_SCREEN_TITLE);

        if (players != null && !players.isEmpty()) {
            System.out.printf("%-15s | %-6s | %-20s | %-6s\n", "Name", "Score", "Time", "Board Dimension");

            for (Player player : players) {
                System.out.printf("%-15s | %-6s | %-20s | %-6s\n",
                        player.getName(),
                        player.getScore(),
                        player.getScore_time(),
                        player.getBoard_dimension()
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
        System.out.println(TextConstant.EXIT_OPTION);

        displayAskUserEnterOption();
    }

    public static void displayMainScreen(Player player) {
        displayScreenTitle(TextConstant.MAIN_SCREEN_TITLE, player.getName());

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
        System.out.println(TextConstant.EXIT_OPTION);

        displayAskUserEnterOption();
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
        System.out.println(TextConstant.EXIT_OPTION);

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

    public static void displayMineSweeperBoard(Cell[][] cells, int mineCount, int revealCount, Player player) {

        /*
         * Get grid size from cells.length
         * */
        int gridSize = cells.length;

        /*
         * Print numbers at the top
         * */
        System.out.print(padRight("", 4, " "));
        for (int number = 0; number < gridSize; number++) {
            System.out.printf(padRight((number + 1) + "", 5, " "));
        }
        System.out.println();

        /*
         * Print cells value
         * */
        for (int row = 0; row < gridSize; row++) {
            System.out.printf(padRight((row + 1) + "", 3, " "));
            for (int column = 0; column < gridSize; column++) {
                System.out.printf(padRight(cells[row][column].toString(), 5, " "));
            }
            System.out.println();
        }

        for (int i = 0; i < gridSize; i++) {
            System.out.printf("%-7s", "-");
        }

        System.out.println();

        displayMineAndRevealCount(mineCount, revealCount, gridSize * gridSize);

        displayScore(player);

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

    public static void displayScore(Player player) {
        System.out.printf(TextConstant.SCORE, player.getScore());
    }

    public static void displayAskPlayerInformation() {
        displayBanner();
        //displayScreenTitle(TextConstant.MINESWEEPER_GAME_TITLE);
        System.out.println(TextConstant.PLAYER_INFORMATION_SUB_TITLE);
        System.out.println(TextConstant.ENTER_NAME);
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

    public static void displayBanner() {
        System.out.println(TextConstant.BANNER);
    }

    public static String padLeft(String inputString, int length, String padChar) {
        return padChar.repeat(length) + inputString;
    }

    public static String padRight(String inputString, int length, String padChar) {
        return inputString + padChar.repeat(length);
    }
}

