package game.events;

import game.GameEngine;
import game.Trader;

public class BrokenCartEvent implements GameEvent {
    @Override
    public String getName() {
        return "Телега сломалась";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        return "Телега сломалась! Потерян целый день, не проехали ни лиги.";
    }
}
