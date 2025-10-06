package game;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GameEngine {

    private final Trader trader;
    private final List<City> cities = new ArrayList<>();
    private City destinationCity;
    private int totalDistance;
    private int distanceTraveled;
    private int dayCounter;
    private final Random rnd = new Random();

    private final List<String> logs = new ArrayList<>();

    public GameEngine(String traderName) {
        this.trader = new Trader(traderName);
    }

    public void initDefaults() {
        cities.clear();
        cities.add(new City("Астерия", new ProductType[] {ProductType.MEAT, ProductType.FLOUR}));
        cities.add(new City("Беллор", new ProductType[] {ProductType.FABRICS}));
        cities.add(new City("Караван", new ProductType[] {ProductType.GRAIN, ProductType.DRIED_FRUIT, ProductType.PAINT}));
        cities.add(new City("Дельмар", new ProductType[] {ProductType.PAINT, ProductType.FABRICS}));
        cities.add(new City("Этинер", new ProductType[] {ProductType.MEAT}));
        cities.add(new City("Форте", new ProductType[] {ProductType.DRIED_FRUIT, ProductType.GRAIN}));

        destinationCity = cities.get(rnd.nextInt(cities.size()));
        totalDistance = 50 + rnd.nextInt(51);
        distanceTraveled = 0;
        dayCounter = 0;
        int startingMoney = 100 + rnd.nextInt(401);
        int cartCapacity = 40 + rnd.nextInt(61);

        trader.setMoney(startingMoney);
        trader.setCart(new Cart(cartCapacity));

        log(String.format("Инициализация: торговец '%s', стартовые деньги: %d монет, вместимость телеги: %d",
                trader.getName(), startingMoney, cartCapacity));
        log(String.format("Цель: %s, расстояние: %d лиг", destinationCity.getName(), totalDistance));
    }

    public void buyInitialProducts() {
        log("--- Начинаем закупку товаров ---");
        List<ProductType> types = new ArrayList<>();
        Collections.addAll(types, ProductType.values());

        Random localRnd = getRandom();

        while (true) {
            if (trader.getMoney() <= 0) {
                log("Деньги закончились — остановка закупок.");
                break;
            }
            if (trader.getCart().getRemainingCapacity() <= 0) {
                log("Телега полна — остановка закупок.");
                break;
            }
            ProductType t = types.get(localRnd.nextInt(types.size()));
            Product template = Product.createFromType(t);

            if (!trader.getCart().canLoad(template)) {
                boolean anyFits = false;
                for (ProductType pt : types) {
                    if (trader.getCart().canLoad(Product.createFromType(pt))) {
                        anyFits = true;
                        break;
                    }
                }
                if (!anyFits) {
                    log("Ни один товар больше не помещается в телегу.");
                    break;
                } else continue;
            }

            double price = template.getPurchasePrice();
            if (trader.getMoney() < price) {
                log(String.format("Не хватает денег на %s (нужно %.2f, есть %.2f).",
                        template.getType().name(), price, trader.getMoney()));
                break;
            }

            trader.pay(price);
            trader.getCart().load(template);
            log(String.format("Куплен товар: %s, вес %d, цена %.2f, качество %s",
                    template.getType().name(),
                    template.getWeight(),
                    template.getPurchasePrice(),
                    template.getQuality().getName()));
        }

        log("--- Закупка завершена ---");
        log(String.format("После закупки: деньги %.2f, загружено: %d/%d",
                trader.getMoney(),
                trader.getCart().getUsedCapacity(),
                trader.getCart().getCapacity()));

        System.out.println();
        System.out.println("Купленные товары:");
        trader.getCart().getProducts().forEach(p -> {
            System.out.printf(" - %s (вес %d) цена=%.2f качество=%s%n",
                    p.getType().name(), p.getWeight(), p.getPurchasePrice(), p.getQuality().getName());
        });
        System.out.println();
    }

    public void run() {
        log("--- Начинаем путь ---");
        System.out.printf("Торговец %s отправляется в %s. Всего %d лиг.%n%n", trader.getName(), destinationCity.getName(), totalDistance);

        while (true) {
            dayCounter++;

            int baseSpeed = 1 + rnd.nextInt(5);
            int eventCode = rnd.nextInt(8);
            int dayTravel = baseSpeed;
            String eventDesc = "Обычный день";

            switch (eventCode) {
                case 0: eventDesc = "Обычный день"; break;
                case 1:
                    eventDesc = "Дождь";
                    dayTravel = Math.max(0, baseSpeed - 2);
                    if (!trader.getCart().getProducts().isEmpty() && rnd.nextDouble() < 0.2) {
                        Product p = trader.getCart().getProducts().get(rnd.nextInt(trader.getCart().getProducts().size()));
                        p.degrade();
                        log(String.format("Событие: дождь. Товар %s ухудшил качество до %s", p.getType(), p.getQuality().getName()));
                    }
                    break;
                case 2:
                    eventDesc = "Ровная дорога";
                    dayTravel = Math.min(10, baseSpeed + 2);
                    break;
                case 3:
                    eventDesc = "Телега сломалась";
                    dayTravel = 0;
                    break;
                case 4:
                    eventDesc = "Река";
                    dayTravel = 1 + rnd.nextInt(2);
                    break;
                case 5:
                    eventDesc = "Встретил местного";
                    dayTravel = baseSpeed + (3 + rnd.nextInt(4));
                    break;
                case 6:
                    eventDesc = "Разбойники";
                    if (trader.getMoney() > 0 && rnd.nextBoolean()) {
                        double loss = Math.min(trader.getMoney(), 10 + rnd.nextInt(41));
                        trader.pay(loss);
                        log(String.format("Разбойники отняли деньги: %.2f", loss));
                    } else {
                        Product stolen = trader.getCart().removeBestProduct();
                        if (stolen != null) {
                            log(String.format("Разбойники отобрали товар: %s (качество %s, цена покупки %.2f)",
                                    stolen.getType(), stolen.getQuality().getName(), stolen.getPurchasePrice()));
                        } else {
                            log("Разбойники пытались отобрать, но у торговца ничего не было.");
                        }
                    }
                    break;
                case 7:
                    eventDesc = "Придорожный трактир";
                    boolean stop = trader.chooseStopInInn();
                    if (stop) {
                        double cost = 5 + rnd.nextInt(16);
                        trader.pay(cost);
                        log(String.format("Торговец остановился в трактире и потратил %.2f на еду/ночлег", cost));
                        if (!trader.getCart().getProducts().isEmpty() && rnd.nextDouble() < 0.4) {
                            int sells = 1 + rnd.nextInt(Math.min(2, trader.getCart().getProducts().size()));
                            for (int i = 0; i < sells; i++) {
                                Product sold = trader.getCart().removeRandomProduct();
                                if (sold != null) {
                                    double revenue = sold.getSalePrice() * 0.9;
                                    trader.receive(revenue);
                                    log(String.format("В трактире продан товар %s за %.2f", sold.getType(), revenue));
                                }
                            }
                        }
                    } else {
                        log("Торговец проехал мимо трактира.");
                    }
                    break;
            }

            addProgress(dayTravel);

            if (dayTravel > 0) {
                log(String.format("День %d: %s. Базовая скорость %d -> прошли %d лиг. Пройдено %d/%d.",
                        dayCounter, eventDesc, baseSpeed, dayTravel, Math.min(distanceTraveled, totalDistance), totalDistance));
            } else {
                log(String.format("День %d: %s. Ничего не прошли. Пройдено %d/%d.",
                        dayCounter, eventDesc, Math.min(distanceTraveled, totalDistance), totalDistance));
            }

            if (distanceTraveled >= totalDistance) {
                log(String.format("Торговец пришёл в %s (через %d дней).", destinationCity.getName(), dayCounter));
                settle();
                break;
            }

            if (dayCounter > 1000) {
                log("Превышен предел дней (предохранитель). Завершаем игру.");
                settle();
                break;
            }
        }

        System.out.println();
        System.out.println("=== Лог путешествия ===");
        logs.forEach(System.out::println);
    }

    public Random getRandom() {
        return rnd;
    }

    public void addProgress(int distance) {
        if (distance <= 0) return;
        distanceTraveled += distance;
        if (distanceTraveled > totalDistance) distanceTraveled = totalDistance;
    }

    public City getRandomCity() {
        if (cities.isEmpty()) return null;
        return cities.get(rnd.nextInt(cities.size()));
    }

    public void changeDestination(City newCity) {
        if (newCity == null) return;
        this.destinationCity = newCity;
        int newRemaining = 50 + rnd.nextInt(51);
        this.totalDistance = this.distanceTraveled + newRemaining;
        log(String.format("Маршрут изменён: новая цель %s. Оставшееся расстояние ~%d лиг.", newCity.getName(), newRemaining));
    }

    private void settle() {
        System.out.println();
        System.out.println("=== Прибытие в город: расчёт продаж ===");
        double totalRevenue = trader.sellAll(destinationCity);
        double remainingMoney = trader.getMoney();
        System.out.printf("Выручка от продажи: %.2f%n", totalRevenue);
        System.out.printf("Итоговый баланс: %.2f%n", remainingMoney);
        log(String.format("Продали на %.2f. У торговца теперь %.2f монет.", totalRevenue, remainingMoney));
    }

    private void log(String s) {
        logs.add(s);
        System.out.println(s);
    }

    public Trader getTrader() { return trader; }
    public List<City> getCities() { return cities; }
    public City getDestinationCity() { return destinationCity; }
    public int getTotalDistance() { return totalDistance; }
    public void setTotalDistance(int totalDistance) { this.totalDistance = totalDistance; }
    public int getDistanceTraveled() { return distanceTraveled; }
    public int getDayCounter() { return dayCounter; }
}
