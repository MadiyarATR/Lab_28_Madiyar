package game;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Cart {
    private final int capacity;
    private int usedCapacity;
    private final List<Product> products;
    private final Random rnd = new Random();

    public Cart(int capacity) {
        this.capacity = Math.max(0, capacity);
        this.usedCapacity = 0;
        this.products = new ArrayList<>();
    }

    public int getCapacity() {
        return capacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public int getRemainingCapacity() {
        return capacity - usedCapacity;
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<Product> getProductsCopy() {
        return new ArrayList<>(products);
    }

    public boolean canLoad(Product p) {
        if (p == null) return false;
        return p.getWeight() <= getRemainingCapacity();
    }

    public void load(Product p) {
        if (p == null) return;
        if (!canLoad(p)) throw new IllegalArgumentException("Not enough capacity to load product");
        products.add(p);
        usedCapacity += p.getWeight();
    }

    public Product removeBestProduct() {
        if (products.isEmpty()) return null;
        Product best = null;
        double bestVal = Double.NEGATIVE_INFINITY;
        for (Product p : products) {
            double val = p.getSalePrice();
            if (val > bestVal) {
                bestVal = val;
                best = p;
            }
        }
        if (best != null) {
            products.remove(best);
            usedCapacity -= best.getWeight();
            if (usedCapacity < 0) usedCapacity = 0;
        }
        return best;
    }

    public Product removeRandomProduct() {
        if (products.isEmpty()) return null;
        int idx = rnd.nextInt(products.size());
        Product p = products.remove(idx);
        usedCapacity -= p.getWeight();
        if (usedCapacity < 0) usedCapacity = 0;
        return p;
    }

    public void clear() {
        products.clear();
        usedCapacity = 0;
    }

    @Override
    public String toString() {
        return String.format("Cart{capacity=%d, used=%d, items=%d}", capacity, usedCapacity, products.size());
    }
}
