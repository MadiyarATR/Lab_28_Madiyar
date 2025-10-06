package game.events;
import game.GameEngine;
import game.Trader;
import game.Product;

public class BanditEvent implements GameEvent {
    @Override
    public String getName() {
        return "Разбойники";
    }

    @Override
    public String apply(GameEngine engine, Trader trader) {
        if (trader.getMoney() > 20) {
            trader.pay(20);
            return "Разбойники потребовали откуп. Потратили 20 монет.";
        } else if (!trader.getCart().getProducts().isEmpty()) {
            Product stolen = trader.getCart().removeBestProduct();
            return "Разбойники отобрали товар: " + stolen.getType();
        } else {
            return "Разбойники встретились, но ничего не взяли — у нас пусто.";
        }
    }
}
