package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.HashMap;
import java.util.Map;

public enum ScreenName {
    MainScreen("m", "rhlgq"),
    HelpScreen("h", "mq"),
    MineSweeperBoard("g", "l"),
    LeaderboardScreen("l", "meq"),
    SearchLeaderBoardScreen("e", "mlq"),
    RulesScreen("r", "mq"),
    InvalidScreen("invalid", ""),
    Quit("q", "");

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
