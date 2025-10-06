package game.quality;

public class AlmostGone implements Quality {
    @Override
    public double getMultiplier() {
        return 0.25;
    }

    @Override
    public String getName() {
        return "Почти всё пропало";
    }

    @Override
    public Quality degrade() {
        return new TrashQuality();
    }
}
