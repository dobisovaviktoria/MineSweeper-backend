package be.kdg.integration1.team01.gameMineSweeper.view;

public enum ScreenName {
    WelcomeScreen("w", "oiaq"), // login, register player, all players, quit
    LoginScreen("o", "mw"), // main, welcome
    RegisterScreen("i", "mw"), // main, welcome
    AllPlayersScreen("a", "w"), // welcome
    MainScreen("m", "rhlgq"), // rules, help, game, quit
    LoadSessionScreen("d", "mhrg"), // main, help, rules, game, quit
    HelpScreen("h", "mq"), // main, quit
    MineSweeperBoard("g", "l"), // leaderboard
    LeaderboardScreen("l", "meq"), // main, search, quit
    SearchLeaderBoardScreen("e", "mlq"), // main, leaderboard, quit
    RulesScreen("r", "mq"), // main, quit
    InvalidScreen("invalid", ""), //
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
