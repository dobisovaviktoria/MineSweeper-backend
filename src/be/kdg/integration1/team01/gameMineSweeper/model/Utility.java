package be.kdg.integration1.team01.gameMineSweeper.model;

public class Utility {
    public static String padLeft(String inputString, int length, String padChar) {
        return padChar.repeat(length) + inputString;
    }

    public static String padRight(String inputString, int length, String padChar) {
        return inputString + padChar.repeat(length);
    }
}
