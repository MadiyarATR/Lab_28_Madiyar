package game.utils;

import java.util.Scanner;

public class InputUtils {
    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt(String message, int min, int max) {
        int value;
        while (true) {
            System.out.print(message + " (" + min + "-" + max + "): ");
            try {
                value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Некорректный ввод, попробуйте снова.");
        }
    }

    public static String readLine(String message) {
        System.out.print(message + ": ");
        return scanner.nextLine().trim();
    }
}
