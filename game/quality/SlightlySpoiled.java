package game.quality;

public class SlightlySpoiled implements Quality {
    @Override
    public double getMultiplier() {
        return 0.95;
    }

    @Override
    public String getName() {
        return "Слегка испорчено";
    }

    @Override
    public Quality degrade() {
        return new HalfSpoiled();
    }
}
