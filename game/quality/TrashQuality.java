package game.quality;

public class TrashQuality implements Quality {
    @Override
    public double getMultiplier() {
        return 0.1;
    }

    @Override
    public String getName() {
        return "Испорчено в хлам";
    }

    @Override
    public Quality degrade() {
        return this;
    }
}
