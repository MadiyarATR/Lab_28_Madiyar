package game.quality;

public interface Quality {
    double getMultiplier();
    String getName();
    Quality degrade();
}
