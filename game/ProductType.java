package game;

public enum ProductType {
    MEAT("Мясо", 12.0, 5),
    DRIED_FRUIT("Сухофрукты", 9.0, 3),
    GRAIN("Зерно", 6.0, 4),
    FLOUR("Мука", 7.0, 4),
    FABRICS("Ткани", 15.0, 6),
    PAINT("Краска", 20.0, 2);

    private final String displayName;
    private final double basePrice;
    private final int defaultWeight;

    ProductType(String displayName, double basePrice, int defaultWeight) {
        this.displayName = displayName;
        this.basePrice = basePrice;
        this.defaultWeight = defaultWeight;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getDefaultWeight() {
        return defaultWeight;
    }
}
