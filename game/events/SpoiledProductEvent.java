package game.events;

import game.GameEngine;
import game.Trader;
import game.Product;

import java.util.List;

public class SpoiledProductEvent implements GameEvent {
    @Override
    public String getName() {
        return "Товар испортился";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        List<Product> products = trader.getCart().getProducts();
        if (!products.isEmpty()) {
            Product p = products.get(engine.getRandom().nextInt(products.size()));
            p.degrade();
            return "Один из товаров испортился: " + p.getType() + " (" + p.getQuality().getName() + ")";
        }
        return "Нечему портиться, телега пуста.";
    }
}
