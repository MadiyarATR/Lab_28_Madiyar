package game.events;

import game.GameEngine;
import game.Trader;

public class InnEvent implements GameEvent {
    @Override
    public String getName() {
        return "Придорожный трактир";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        if (trader.chooseStopInInn()) {
            double cost = 10;
            trader.pay(cost);
            return "Зашли в трактир, потратили " + cost + " монет на еду и ночлег.";
        } else {
            return "Проехали мимо трактира.";
        }
    }
}
