package game.utils;

public class TextUtils {
    public static String padRight(String text, int length) {
        if (text.length() >= length) return text;
        return text + " ".repeat(length - text.length());
    }

    public static String padLeft(String text, int length) {
        if (text.length() >= length) return text;
        return " ".repeat(length - text.length()) + text;
    }
}
