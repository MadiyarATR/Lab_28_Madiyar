package game.utils;

import java.util.Random;

public class RandomUtils {
    private static final Random random = new Random();

    public static int getInt(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    public static double getDouble(double min, double max) {
        return min + (max - min) * random.nextDouble();
    }

    public static boolean chance(double probability) {
        return random.nextDouble() < probability;
    }

    public static <T> T choose(T[] array) {
        return array[random.nextInt(array.length)];
    }
}

