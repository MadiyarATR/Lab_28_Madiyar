package game.events;

import game.GameEngine;
import game.Trader;

public class OrdinaryDayEvent implements GameEvent {
    @Override
    public String getName() {
        return "Обычный день";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        int distance = engine.getRandom().nextInt(5) + 1;
        engine.addProgress(distance);
        return "Ничего не произошло. Проехали " + distance + " лиг.";
    }
}
