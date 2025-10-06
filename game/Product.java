package game;

import game.quality.Quality;
import game.quality.NormalQuality;

import java.util.concurrent.atomic.AtomicInteger;

public class Product {

    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1);

    private final int id;
    private final ProductType type;
    private final int weight;
    private final double purchasePrice;
    private Quality quality;

    public Product(ProductType type, int weight, double purchasePrice, Quality quality) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.type = type;
        this.weight = weight;
        this.purchasePrice = purchasePrice;
        this.quality = quality != null ? quality : new NormalQuality();
    }

    public static Product createFromType(ProductType type) {
        int w = type.getDefaultWeight();
        double price = type.getBasePrice();
        return new Product(type, w, price, new NormalQuality());
    }

    public ProductType getType() { return type; }
    public int getWeight() { return weight; }
    public double getPurchasePrice() { return purchasePrice; }
    public Quality getQuality() { return quality; }

    public String getQualityName() {
        return quality != null ? quality.getName() : "Unknown";
    }

    public double getSalePrice() {
        double mult = quality != null ? quality.getMultiplier() : 1.0;
        return purchasePrice * mult;
    }

    public void degrade() {
        if (quality != null) {
            quality = quality.degrade();
        }
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d,type=%s,wt=%d,price=%.2f,qual=%s}", id, type.name(), weight, purchasePrice, getQualityName());
    }
}
