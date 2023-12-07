package be.kdg.integration1.team01.gameMineSweeper.model;

public final class TextConstant {
    public static final String QUIT_OPTION = "Q. Quit";
    public static final String MAIN_PAGE_OPTION = "M. Main Page";
    public static final String RULES_PAGE_OPTION = "R. Rules";
    public static final String HELP_PAGE_OPTION = "H. Help";
    public static final String LEADERBOARD_PAGE_OPTION = "L. Leaderboard";
    public static final String LEADERBOARD_SEARCH_OPTION = "F. Search player";
    public static final String ENTER_NAME_LEADERBOARD = "Enter name:";
    public static final String GAME_BOARD_PAGE_OPTION = "G. Game board (start)";
    public static final String ENTER_NUMBER_OF_OPTION = "Please enter the letter of the option: ";
    public static final String ENTER_ROW_NUMBER = "Enter the row number: ";
    public static final String ENTER_COLUMN_NUMBER = "Enter the column number: ";
    public static final String LEADERBOARD_SEARCH_NAME_TEXT = "High scores of ";
    public static final String DO_YOU_WANT_FLAG = "Do you want to flag it (n default/y)? ";
    public static final String MAIN_SCREEN_TITLE = "Welcome";
    public static final String LEADERBOARD_SEARCH_TITLE = "Search";
    public static final String LEADERBOARD_SCREEN_TITLE = "Leaderboard";
    public static final String LEADERBOARD_SEARCH_SCREEN_TITLE = "Leaderboard search";
    public static final String RULES_SCREEN_TITLE = "Rules";
    public static final String HELP_SCREEN_TITLE = "Help";
    public static final String MINESWEEPER_GAME_BOARD_SCREEN_TITLE = "Mine Sweeper Game";
    public static final String INVALID_COMMAND = Ansi.Red.colorize("Invalid option! please enter a valid option.");
    public static final String INVALID_POINT = Ansi.Red.colorize("Invalid point!");
    public static final String INVALID_INPUT = Ansi.Red.colorize("Invalid input! please enter a valid input.");
    public static final String INVALID_ROW_COLUMN_NUMBER = Ansi.Red.colorize("Invalid row or column number!\nPlease enter a valid row and column between 1 and %s");
    public static final String MINE_AND_REVEAL_COUNT = "Mine: %-14s Revealed Cells: %s of %s";
    public static final String NAME_INVALID = "Name is invalid";
    public static final String MINESWEEPER_GAME_TITLE = "Mine Sweeper Game";
    public static final String PLAYER_INFORMATION_SUB_TITLE = "Player Information";
    public static final String ENTER_NAME = "Please enter your name: ";
    public static final String DEFAULT_PLAYER_NAME = "Player ";
    public static final String OPTIONS = "The options:";
    public static final String NO_PLAYERS = "There are no players stored";
    public static final String LOST_GAME = "Sorry! You have lost the game, good luck next time.";
    public static final String WON_GAME = "Well done! You have won.";
    public static final String SCORE = "Your Score: %d%n";
    public static final String BANNER = """
             ___ ___  ____  ____     ___       _____ __    __    ___    ___  ____   ___  ____  
            |   |   ||    ||    \\   /  _]     / ___/|  |__|  |  /  _]  /  _]|    \\ /  _]|    \\ 
            | _   _ | |  | |  _  | /  [_     (   \\_ |  |  |  | /  [_  /  [_ |  o  )  [_ |  D  )
            |  \\_/  | |  | |  |  ||    _]     \\__  ||  |  |  ||    _]|    _]|   _/    _]|    / 
            |   |   | |  | |  |  ||   [_      /  \\ ||  `  '  ||   [_ |   [_ |  | |   [_ |    \\ 
            |   |   | |  | |  |  ||     |     \\    | \\      / |     ||     ||  | |     ||  .  \\
            |___|___||____||__|__||_____|      \\___|  \\_/\\_/  |_____||_____||__| |_____||__|\\_|
             """;
    public static final String PRESS_ENTER = Ansi.Green.colorize("Press enter to continue!");
    public static final String QUIT_GAME = Ansi.Purple.colorize("Thank you for playing Mine Sweeper!");
}

