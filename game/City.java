package game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class City {
    private final String name;
    private final List<ProductType> preferred;

    public City(String name, ProductType[] preferredTypes) {
        this.name = name;
        this.preferred = new ArrayList<>();
        if (preferredTypes != null) {
            this.preferred.addAll(Arrays.asList(preferredTypes));
        }
    }

    public String getName() { return name; }

    public List<ProductType> getPreferred() {
        return new ArrayList<>(preferred);
    }

    public List<ProductType> getDemanded() {
        return getPreferred();
    }

    public boolean buysDouble(ProductType t) {
        return preferred.contains(t);
    }

    @Override
    public String toString() {
        return String.format("City{name=%s,preferred=%s}", name, preferred);
    }
}
