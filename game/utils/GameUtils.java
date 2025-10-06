package game.utils;

import game.events.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GameUtils {
    public static List<GameEvent> defaultEvents() {
        List<GameEvent> list = new ArrayList<>();
        list.add(new OrdinaryDayEvent());
        list.add(new RainEvent());
        list.add(new RoadEvent());
        list.add(new BrokenCartEvent());
        list.add(new RiverEvent());
        list.add(new LocalEvent());
        list.add(new BanditEvent());
        list.add(new InnEvent());
        list.add(new SpoiledProductEvent());
        list.add(new RumorsInnEvent());
        return list;
    }

    public static <T> void shuffle(List<T> l) {
        java.util.Collections.shuffle(l);
    }

    public static <T> List<T> exclude(List<T> list, T item) {
        return list.stream().filter(e -> e != item).collect(Collectors.toList());
    }

    public static String namesOf(List<?> list) {
        return list.stream().map(Object::toString).collect(Collectors.joining(", "));
    }
}
