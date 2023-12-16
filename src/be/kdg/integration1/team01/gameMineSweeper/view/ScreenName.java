package be.kdg.integration1.team01.gameMineSweeper.view;

public enum ScreenName {
    WelcomeScreen("w", "oiaq"), // login, register player, all players, quit
    LoginScreen("o", "mw"), // main, welcome
    RegisterScreen("i", "mw"), // main, welcome
    AllPlayersScreen("a", "w"), // welcome
    MainScreen("m", "rhlgqd"), // rules, help, game, quit, load
    LoadSessionScreen("d", "mq"), // main, quit
    HelpScreen("h", "mq"), // main, quit
    MineSweeperBoard("g", "lm"), // leaderboard
    LeaderboardScreen("l", "meq"), // main, search, quit
    SearchLeaderBoardScreen("e", "mlq"), // main, search, leaderboard, quit
    RulesScreen("r", "mq"), // main, quit
    InvalidScreen("invalid", ""), //
    EmptyScreen("empty", "m"), // main
    Quit("q", ""); //

    public final String letter;
    public final String subScreen;

    private ScreenName(String letter, String subScreen) {
        this.letter = letter;
        this.subScreen = subScreen;
    }

    public static ScreenName valueOfLabel(String letter) {
        for (ScreenName s : values()) {
            if (s.letter.toLowerCase().equals(letter)) {
                return s;
            }
        }
        return InvalidScreen;
    }
}
