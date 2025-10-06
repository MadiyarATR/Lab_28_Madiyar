package game.events;

import game.GameEngine;
import game.Trader;

public class RoadEvent implements GameEvent {
    @Override
    public String getName() {
        return "Ровная дорога";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        int baseSpeed = engine.getRandom().nextInt(5) + 1;
        int distance = Math.min(baseSpeed + 2, 10);
        engine.addProgress(distance);
        return "Ровная дорога! Проехали " + distance + " лиг.";
    }
}
