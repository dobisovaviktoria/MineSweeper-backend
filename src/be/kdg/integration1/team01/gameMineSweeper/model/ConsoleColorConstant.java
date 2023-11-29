package be.kdg.integration1.team01.gameMineSweeper.model;

public class ConsoleColorConstant {
    public final static String RESET = "\u001B[0m";
    public final static String RED_TEXT = "\u001B[31m";
    public final static String GREEN_TEXT = "\u001B[32m";
    public final static String YELLOW_TEXT = "\u001B[33m";
    private static final String BLUE_BLUE = "\u001B[34m";
    private static final String PURPLE_TEXT = "\u001B[35m";

    public static String getColorfulText(String inputString, String color) {
        return color + inputString + RESET;
    }

    public static String getRedText(String inputString) {
        return getColorfulText(inputString, RED_TEXT);
    }
}
