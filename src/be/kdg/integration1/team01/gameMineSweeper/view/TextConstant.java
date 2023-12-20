package be.kdg.integration1.team01.gameMineSweeper.view;

import be.kdg.integration1.team01.gameMineSweeper.model.Ansi;

public final class TextConstant {
    public static final String LOAD_GAME = "D. Load Game";
    public static final String QUIT_OPTION = "Q. Quit";
    public static final String MAIN_PAGE_OPTION = "M. Main Page";
    public static final String RULES_PAGE_OPTION = "R. Rules";
    public static final String HELP_PAGE_OPTION = "H. Help";
    public static final String LEADERBOARD_PAGE_OPTION = "L. Leaderboard";
    public static final String LEADERBOARD_SEARCH_OPTION = "E. Search Player";
    public static final String GAME_BOARD_PAGE_OPTION = "G. Mine Sweeper Game (Start)";
    public static final String LOGIN_OPTION = "O. Login";
    public static final String REGISTER_OPTION = "I. Register";
    public static final String ALL_PLAYERS_OPTION = "A. All Players";
    public static final String ENTER_NAME_LEADERBOARD = "Enter name:";
    public static final String PAUSE_GAME_LETTER = "p";
    public static final String SAVE_GAME_LETTER = "s";
    public static final String PAUSE_SAVE_GAME = "Press \"P\" -> Pause || \"S\" -> Save then return to main page";
    public static final String ENTER_NUMBER_OF_OPTION = "Please enter the letter of the option: ";
    public static final String ENTER_ROW_NUMBER = "Enter the row number: ";
    public static final String ENTER_COLUMN_NUMBER = "Enter the column number: ";
    public static final String LEADERBOARD_SEARCH_NAME_TEXT = "High scores of ";
    public static final String YOUR_SCORE = "Your score is: ";
    public static final String YOUR_BOARD_ID = "Your board id is: ";
    public static final String YOUR_LEVEL = "Your level is: ";
    public static final String YOUR_BOARD_DIMENSION = "Your board dimension is: ";
    public static final String NO_PREVIOUS_GAME = "Sorry, you don't have any saved games.";
    public static final String DO_YOU_WANT_FLAG = "Do you want to flag it (n default/y)? ";
    public static final String INVALID_COMMAND = Ansi.Red.colorize("Invalid option! please enter a valid option.");
    public static final String INVALID_POINT = Ansi.Red.colorize("Invalid point!");
    public static final String INVALID_INPUT = Ansi.Red.colorize("Invalid input! please enter a valid input.");
    public static final String INVALID_ROW_COLUMN_NUMBER = Ansi.Red.colorize("Invalid row or column number!\nPlease enter a valid row and column between 1 and %s");
    public static final String MINE_AND_REVEAL_COUNT = "Mine: %-14s Revealed Cells: %s of %s";
    public static final String NAME_INVALID = "Name is invalid";
    public static final String MINESWEEPER_GAME_TITLE = "Mine Sweeper Game";
    public static final String PLAYER_INFORMATION_SUB_TITLE = "Player Information";
    public static final String ENTER_FIRST_NAME = "Please enter first name: ";
    public static final String ENTER_LAST_NAME = "Please enter last name: ";
    public static final String ENTER_ID = "Please enter your ID: ";
    public static final String PLAYER_EXISTS = Ansi.Red.colorize("Player is already exists.");
    public static final String PLAYER_NOT_EXISTS = Ansi.Red.colorize("Player does not exists.");
    public static final String OPTIONS = "The options:";
    public static final String NO_PLAYERS = "There are no players stored";
    public static final String NO_GAMES = "There are no saved games";
    public static final String PRESS_ENTER = Ansi.Green.colorize("Press ENTER to continue!");
    public static final String QUIT_GAME = Ansi.Purple.colorize("Thank you for playing Mine Sweeper!");
    public static final String SCORE = "Your Score: %d%n";
    public static final String MAIN_SCREEN_TITLE = "Welcome";
    public static final String FINISHED_GAME = "This game is already finished. Start a new one.";
    public static final String LOGIN_SCREEN_TITLE = """
             _       ___    ____  ____  ____ 
            | |     /   \\  /    ||    ||    \\
            | |    |     ||   __| |  | |  _  |
            | |___ |  O  ||  |  | |  | |  |  |
            |     ||     ||  |_ | |  | |  |  |
            |     ||     ||     | |  | |  |  |
            |_____| \\___/ |___,_||____||__|__|
            """;
    public static final String REGISTER_SCREEN_TITLE = """
             ____     ___   ____  ____ _____ ______    ___  ____ 
            |    \\   /  _] /    ||    / ___/|      |  /  _]|    \\
            |  D  ) /  [_ |   __| |  (   \\_ |      | /  [_ |  D  )
            |    / |    _]|  |  | |  |\\__  ||_|  |_||    _]|    /
            |    \\ |   [_ |  |_ | |  |/  \\ |  |  |  |   [_ |    \\
            |  .  \\|     ||     | |  |\\    |  |  |  |     ||  .  \\
            |__|\\_||_____||___,_||____|\\___|  |__|  |_____||__|\\_|
            """;
    public static final String ALL_PLAYERS_SCREEN_TITLE = """
              ____  _      _          ____  _       ____  __ __    ___  ____    _____
             /    || |    | |        |    \\| |     /    ||  |  |  /  _]|    \\  / ___/
            |  o  || |    | |        |  o  ) |    |  o  ||  |  | /  [_ |  D  )(   \\_
            |     || |___ | |___     |   _/| |___ |     ||  ~  ||    _]|    /  \\__  |
            |  _  ||     ||     |    |  |  |     ||  _  ||___, ||   [_ |    \\  /  \\ |
            |  |  ||     ||     |    |  |  |     ||  |  ||     ||     ||  .  \\ \\    |
            |__|__||_____||_____|    |__|  |_____||__|__||____/ |_____||__|\\_|  \\___|
            """;
    public static final String LOAD_SCREEN_TITLE = """
             _       ___    ____  ___    ____  ____    ____
            | |     /   \\  /    ||   \\  |    ||    \\  /    |
            | |    |     ||  o  ||    \\  |  | |  _  ||   __|
            | |___ |  O  ||     ||  D  | |  | |  |  ||  |  |
            |     ||     ||  _  ||     | |  | |  |  ||  |_ |
            |     ||     ||  |  ||     | |  | |  |  ||     |
            |_____| \\___/ |__|__||_____||____||__|__||___,_|
            """;
    public static final String LEADERBOARD_SEARCH_TITLE = """
              _____   ___   ____  ____      __  __ __
             / ___/  /  _] /    ||    \\    /  ]|  |  |
            (   \\_  /  [_ |  o  ||  D  )  /  / |  |  |
             \\__  ||    _]|     ||    /  /  /  |  _  |
             /  \\ ||   [_ |  _  ||    \\ /   \\_ |  |  |
             \\    ||     ||  |  ||  .  \\\\     ||  |  |
              \\___||_____||__|__||__|\\_| \\____||__|__|
            """;
    public static final String LEADERBOARD_SCREEN_TITLE = """
             _        ___   ____  ___      ___  ____   ____    ___    ____  ____   ___ 
            | |      /  _] /    ||   \\    /  _]|    \\ |    \\  /   \\  /    ||    \\ |   \\
            | |     /  [_ |  o  ||    \\  /  [_ |  D  )|  o  )|     ||  o  ||  D  )|    \\
            | |___ |    _]|     ||  D  ||    _]|    / |     ||  O  ||     ||    / |  D  |
            |     ||   [_ |  _  ||     ||   [_ |    \\ |  O  ||     ||  _  ||    \\ |     |
            |     ||     ||  |  ||     ||     ||  .  \\|     ||     ||  |  ||  .  \\|     |
            |_____||_____||__|__||_____||_____||__|\\_||_____| \\___/ |__|__||__|\\_||_____|
            """;
    public static final String LEADERBOARD_SEARCH_SCREEN_TITLE = """
             _        ___   ____  ___      ___  ____   ____    ___    ____  ____   ___ 
            | |      /  _] /    ||   \\    /  _]|    \\ |    \\  /   \\  /    ||    \\ |   \\
            | |     /  [_ |  o  ||    \\  /  [_ |  D  )|  o  )|     ||  o  ||  D  )|    \\
            | |___ |    _]|     ||  D  ||    _]|    / |     ||  O  ||     ||    / |  D  |
            |     ||   [_ |  _  ||     ||   [_ |    \\ |  O  ||     ||  _  ||    \\ |     |
            |     ||     ||  |  ||     ||     ||  .  \\|     ||     ||  |  ||  .  \\|     |
            |_____||_____||__|__||_____||_____||__|\\_||_____| \\___/ |__|__||__|\\_||_____|
                                                                                        
                          _____   ___   ____  ____      __  __ __                       
                         / ___/  /  _] /    ||    \\    /  ]|  |  |                      
                        (   \\_  /  [_ |  o  ||  D  )  /  / |  |  |                      
                         \\__  ||    _]|     ||    /  /  /  |  _  |                      
                         /  \\ ||   [_ |  _  ||    \\ /   \\_ |  |  |                      
                         \\    ||     ||  |  ||  .  \\\\     ||  |  |                      
                          \\___||_____||__|__||__|\\_| \\____||__|__|
            """;
    public static final String RULES_SCREEN_TITLE = """
             ____  __ __  _        ___  _____
            |    \\|  |  || |      /  _]/ ___/
            |  D  )  |  || |     /  [_(   \\_
            |    /|  |  || |___ |    _]\\__  |
            |    \\|  :  ||     ||   [_ /  \\ |
            |  .  \\     ||     ||     |\\    |
            |__|\\_|\\__,_||_____||_____| \\___|
            """;
    public static final String HELP_SCREEN_TITLE = """
             __ __    ___  _      ____ 
            |  |  |  /  _]| |    |    \\
            |  |  | /  [_ | |    |  o  )
            |  _  ||    _]| |___ |   _/
            |  |  ||   [_ |     ||  |  
            |  |  ||     ||     ||  |  
            |__|__||_____||_____||__|
            """;
    public static final String MINESWEEPER_GAME_BOARD_SCREEN_TITLE = """
            ___ ___  ____  ____     ___  _____ __    __    ___    ___  ____   ___  ____ 
            |   |   ||    ||    \\   /  _]/ ___/|  |__|  |  /  _]  /  _]|    \\ /  _]|    \\
            | _   _ | |  | |  _  | /  [_(   \\_ |  |  |  | /  [_  /  [_ |  o  )  [_ |  D  )
            |  \\_/  | |  | |  |  ||    _]\\__  ||  |  |  ||    _]|    _]|   _/    _]|    /
            |   |   | |  | |  |  ||   [_ /  \\ ||  `  '  ||   [_ |   [_ |  | |   [_ |    \\
            |   |   | |  | |  |  ||     |\\    | \\      / |     ||     ||  | |     ||  .  \\
            |___|___||____||__|__||_____| \\___|  \\_/\\_/  |_____||_____||__| |_____||__|\\_|
                                                                                         
                                  ____   ____  ___ ___    ___                            
                                 /    | /    ||   |   |  /  _]                           
                                |   __||  o  || _   _ | /  [_                            
                                |  |  ||     ||  \\_/  ||    _]                           
                                |  |_ ||  _  ||   |   ||   [_                            
                                |     ||  |  ||   |   ||     |                           
                                |___,_||__|__||___|___||_____|
            """;
    public static final String LOST_GAME = """
                                                              _____  ___   ____   ____   __ __  __                                                                  
                                                             / ___/ /   \\ |    \\ |    \\ |  |  ||  |                                                                 
                                                            (   \\_ |     ||  D  )|  D  )|  |  ||  |                                                                 
                                                             \\__  ||  O  ||    / |    / |  ~  ||__|                                                                 
                                                             /  \\ ||     ||    \\ |    \\ |___, | __                                                                  
                                                             \\    ||     ||  .  \\|  .  \\|     ||  |                                                                 
                                                              \\___| \\___/ |__|\\_||__|\\_||____/ |__|                                                                 
                                                                                                                                                                    
             __ __   ___   __ __      __ __   ____  __ __    ___      _       ___   _____ ______      ______  __ __    ___       ____   ____  ___ ___    ___        
            |  |  | /   \\ |  |  |    |  |  | /    ||  |  |  /  _]    | |     /   \\ / ___/|      |    |      ||  |  |  /  _]     /    | /    ||   |   |  /  _]       
            |  |  ||     ||  |  |    |  |  ||  o  ||  |  | /  [_     | |    |     (   \\_ |      |    |      ||  |  | /  [_     |   __||  o  || _   _ | /  [_        
            |  ~  ||  O  ||  |  |    |  _  ||     ||  |  ||    _]    | |___ |  O  |\\__  ||_|  |_|    |_|  |_||  _  ||    _]    |  |  ||     ||  \\_/  ||    _]       
            |___, ||     ||  :  |    |  |  ||  _  ||  :  ||   [_     |     ||     |/  \\ |  |  |        |  |  |  |  ||   [_     |  |_ ||  _  ||   |   ||   [_  __    
            |     ||     ||     |    |  |  ||  |  | \\   / |     |    |     ||     |\\    |  |  |        |  |  |  |  ||     |    |     ||  |  ||   |   ||     ||  |   
            |____/  \\___/  \\__,_|    |__|__||__|__|  \\_/  |_____|    |_____| \\___/  \\___|  |__|        |__|  |__|__||_____|    |___,_||__|__||___|___||_____||_ |   
                                                                                                                                                               \\|   
              ____   ___    ___   ___        _      __ __    __  __  _      ____     ___  __ __  ______      ______  ____  ___ ___    ___                           
             /    | /   \\  /   \\ |   \\      | |    |  |  |  /  ]|  |/ ]    |    \\   /  _]|  |  ||      |    |      ||    ||   |   |  /  _]                          
            |   __||     ||     ||    \\     | |    |  |  | /  / |  ' /     |  _  | /  [_ |  |  ||      |    |      | |  | | _   _ | /  [_                           
            |  |  ||  O  ||  O  ||  D  |    | |___ |  |  |/  /  |    \\     |  |  ||    _]|_   _||_|  |_|    |_|  |_| |  | |  \\_/  ||    _]                          
            |  |_ ||     ||     ||     |    |     ||  :  /   \\_ |     \\    |  |  ||   [_ |     |  |  |        |  |   |  | |   |   ||   [_                           
            |     ||     ||     ||     |    |     ||     \\     ||  .  |    |  |  ||     ||  |  |  |  |        |  |   |  | |   |   ||     |                          
            |___,_| \\___/  \\___/ |_____|    |_____| \\__,_|\\____||__|\\_|    |__|__||_____||__|__|  |__|        |__|  |____||___|___||_____|
            """;
    public static final String WON_GAME = """
                 __    __    ___  _      _          ___     ___   ____     ___  __          
                |  |__|  |  /  _]| |    | |        |   \\   /   \\ |    \\   /  _]|  |         
                |  |  |  | /  [_ | |    | |        |    \\ |     ||  _  | /  [_ |  |         
                |  |  |  ||    _]| |___ | |___     |  D  ||  O  ||  |  ||    _]|__|         
                |  `  '  ||   [_ |     ||     |    |     ||     ||  |  ||   [_  __          
                 \\      / |     ||     ||     |    |     ||     ||  |  ||     ||  |         
                  \\_/\\_/  |_____||_____||_____|    |_____| \\___/ |__|__||_____||__|         
                                                                                            
             __ __   ___   __ __      __ __   ____  __ __    ___      __    __   ___   ____ 
            |  |  | /   \\ |  |  |    |  |  | /    ||  |  |  /  _]    |  |__|  | /   \\ |    \\
            |  |  ||     ||  |  |    |  |  ||  o  ||  |  | /  [_     |  |  |  ||     ||  _  |
            |  ~  ||  O  ||  |  |    |  _  ||     ||  |  ||    _]    |  |  |  ||  O  ||  |  |
            |___, ||     ||  :  |    |  |  ||  _  ||  :  ||   [_     |  `  '  ||     ||  |  |
            |     ||     ||     |    |  |  ||  |  | \\   / |     |     \\      / |     ||  |  |
            |____/  \\___/  \\__,_|    |__|__||__|__|  \\_/  |_____|      \\_/\\_/   \\___/ |__|__|
            """;
    public static final String BANNER = """
             ___ ___  ____  ____     ___       _____ __    __    ___    ___  ____   ___  ____  
            |   |   ||    ||    \\   /  _]     / ___/|  |__|  |  /  _]  /  _]|    \\ /  _]|    \\ 
            | _   _ | |  | |  _  | /  [_     (   \\_ |  |  |  | /  [_  /  [_ |  o  )  [_ |  D  )
            |  \\_/  | |  | |  |  ||    _]     \\__  ||  |  |  ||    _]|    _]|   _/    _]|    / 
            |   |   | |  | |  |  ||   [_      /  \\ ||  `  '  ||   [_ |   [_ |  | |   [_ |    \\ 
            |   |   | |  | |  |  ||     |     \\    | \\      / |     ||     ||  | |     ||  .  \\
            |___|___||____||__|__||_____|      \\___|  \\_/\\_/  |_____||_____||__| |_____||__|\\_|
             """;
}

