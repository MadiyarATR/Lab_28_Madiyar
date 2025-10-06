package game.quality;

public class HalfSpoiled implements Quality {
    @Override
    public double getMultiplier() {
        return 0.55;
    }

    @Override
    public String getName() {
        return "Половина испортилась";
    }

    @Override
    public Quality degrade() {
        return new AlmostGone();
    }
}
