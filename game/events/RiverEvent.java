package game.events;
import game.GameEngine;
import game.Trader;

public class RiverEvent implements GameEvent {
    @Override
    public String getName() {
        return "Река";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        int distance = engine.getRandom().nextInt(2) + 1;
        engine.addProgress(distance);
        return "Пришлось искать брод через реку. Потратили целый день, прошли " + distance + " лиги.";
    }
}
