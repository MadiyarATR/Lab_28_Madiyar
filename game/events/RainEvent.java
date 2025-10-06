package game.events;

import game.GameEngine;
import game.Trader;
import game.Product;

import java.util.List;

public class RainEvent implements GameEvent {
    @Override
    public String getName() {
        return "Дождь";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        int baseSpeed = engine.getRandom().nextInt(5) + 1;
        int distance = Math.max(0, baseSpeed - 2);
        engine.addProgress(distance);

        if (!trader.getCart().getProducts().isEmpty() && engine.getRandom().nextInt(100) < 20) {
            List<Product> products = trader.getCart().getProducts();
            Product p = products.get(engine.getRandom().nextInt(products.size()));
            p.degrade();
            return "Шёл дождь. Скорость уменьшилась. Проехали " + distance + " лиг. Товар '" + p.getType() + "' немного испортился.";
        }

        return "Шёл дождь. Скорость уменьшилась. Проехали " + distance + " лиг.";
    }
}
