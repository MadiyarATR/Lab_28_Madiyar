package game.events;

import game.GameEngine;
import game.Trader;

public interface GameEvent {
    String getName();
    String apply(GameEngine engine, Trader trader);
}
