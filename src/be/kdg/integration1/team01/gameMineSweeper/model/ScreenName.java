package be.kdg.integration1.team01.gameMineSweeper.model;

import java.util.HashMap;
import java.util.Map;

public enum ScreenName {
    MainScreen("m", "hglsrq"),
    HelpScreen("h", "mq"),
    MineSweeperBoard("g", ""),
    LeaderboardScreen("l", ""),
    SearchLeaderBoardScreen("s", ""),
    RulesScreen("r", ""),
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
