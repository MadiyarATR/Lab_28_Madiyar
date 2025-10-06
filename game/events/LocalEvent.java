package game.events;
import game.GameEngine;
import game.Trader;

public class LocalEvent implements GameEvent {
    @Override
    public String getName() {
        return "Встретил местного";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        int baseSpeed = engine.getRandom().nextInt(5) + 1;
        int bonus = engine.getRandom().nextInt(4) + 3;
        int distance = baseSpeed + bonus;
        engine.addProgress(distance);
        return "Встретили местного, показал короткий путь! Проехали " + distance + " лиг.";
    }
}
