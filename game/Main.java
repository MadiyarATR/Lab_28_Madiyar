package game;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Торговый симулятор ===");
        System.out.println("Нажмите Enter для старта (можно ввести имя торговца), или введите имя и Enter:");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim();
        String traderName = input.isEmpty() ? "Бардо" : input;

        GameEngine engine = new GameEngine(traderName);
        engine.initDefaults();

        engine.buyInitialProducts();

        engine.run();
        sc.close();
    }
}
