package game.events;

import game.GameEngine;
import game.Trader;
import game.City;
import game.Product;

import java.util.List;

public class RumorsInnEvent implements GameEvent {
    @Override
    public String getName() {
        return "Трактир со слухами";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        if (trader.hasChangedDestination()) {
            return "Заехали в трактир, но новых слухов для нас нет.";
        }

        City newCity = engine.getRandomCity();
        List<Product> products = trader.getCart().getProducts();

        boolean hasPreferred = products.stream()
                .anyMatch(p -> newCity.getDemanded().contains(p.getType()));

        if (hasPreferred && trader.decideToChangeCity(newCity, engine)) {
            engine.changeDestination(newCity);
            trader.setChangedDestination(true);
            return "Слухи: в городе " + newCity.getName() + " скупают наши товары! Меняем направление.";
        }

        return "Зашли в трактир, но слухи нас не заинтересовали.";
    }
}
