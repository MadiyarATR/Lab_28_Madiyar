package game.quality;

public class NormalQuality implements Quality {
    @Override
    public double getMultiplier() {
        return 1.2;
    }

    @Override
    public String getName() {
        return "Нормальное";
    }

    @Override
    public Quality degrade() {
        return new SlightlySpoiled();
    }
}
