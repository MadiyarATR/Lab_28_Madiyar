package game;

import game.quality.NormalQuality;

import java.util.Random;

public class Trader {
    private final String name;
    private double money;
    private Cart cart;
    private boolean changedDestination = false;
    private final Random rnd = new Random();

    public Trader(String name) {
        this.name = name;
        this.money = 0;
        this.cart = new Cart(50);
    }

    public String getName() { return name; }
    public double getMoney() { return money; }
    public void setMoney(double money) { this.money = money; }
    public Cart getCart() { return cart; }
    public void setCart(Cart cart) { this.cart = cart; }

    public boolean hasChangedDestination() { return changedDestination; }
    public void setChangedDestination(boolean v) { this.changedDestination = v; }

    public void pay(double amount) {
        if (amount <= 0) return;
        money -= amount;
        if (money < 0) money = 0;
    }

    public void receive(double amount) {
        if (amount <= 0) return;
        money += amount;
    }

    public boolean decideToStopAtInn() {
        if (cart.getProducts().isEmpty()) return false;
        double baseChance = money < 100 ? 0.7 : 0.35;
        return rnd.nextDouble() < baseChance;
    }

    public boolean chooseStopInInn() {
        return decideToStopAtInn();
    }

    public boolean decideToChangeCity(City newCity, GameEngine engine) {
        if (newCity == null) return false;
        if (hasChangedDestination()) return false;

        City currentDest = engine.getDestinationCity();
        double currentExpected = 0.0;
        double newExpected = 0.0;

        for (Product p : cart.getProducts()) {
            double baseSale = p.getSalePrice();
            if (currentDest != null && currentDest.buysDouble(p.getType())) {
                currentExpected += baseSale * 2.0;
            } else {
                currentExpected += baseSale;
            }
            if (newCity.buysDouble(p.getType())) {
                newExpected += baseSale * 2.0;
            } else {
                newExpected += baseSale;
            }
        }

        newExpected *= 0.9;

        return newExpected > currentExpected * 1.05;
    }

    public double sellAll(City city) {
        double total = 0.0;
        for (Product p : cart.getProductsCopy()) {
            double sale = p.getSalePrice();
            if (city.buysDouble(p.getType())) sale *= 2.0;
            sale = Math.round(sale * 100.0) / 100.0;
            total += sale;
        }
        cart.clear();
        receive(total);
        return total;
    }

    @Override
    public String toString() {
        return String.format("Trader{name=%s, money=%.2f, cart=%s}", name, money, cart);
    }
}
