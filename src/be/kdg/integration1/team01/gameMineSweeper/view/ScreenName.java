package be.kdg.integration1.team01.gameMineSweeper.view;

public enum ScreenName {
    WelcomeScreen("w", "oiawq"), // login, register player, all players, welcome, quit
    LoginScreen("o", "mwiaoq"), // main, welcome, register, all players, login, quit
    RegisterScreen("i", "mwiaoq"), // main, welcome, register, all players, login, quit
    AllPlayersScreen("a", "wiaoq"), // welcome, register, all players, login, quit
    MainScreen("m", "rhlgqd"), // rules, help, game, quit, load
    LoadSessionScreen("d", "mglq"), // main, game, leaderboard, quit
    HelpScreen("h", "mq"), // main, quit
    MineSweeperBoard("g", "lmg"), // leaderboard
    LeaderboardScreen("l", "meq"), // main, search, quit
    SearchLeaderBoardScreen("e", "mlq"), // main, search, leaderboard, quit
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
