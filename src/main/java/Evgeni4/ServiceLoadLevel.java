package Evgeni4;

public enum ServiceLoadLevel {
    LOW(1),
    MEDIUM(1.2),
    HIGH(1.4),
    VERY_HIGH(1.6);

    private final double loadCoefficient;

    ServiceLoadLevel(double loadCoefficient) {
        this.loadCoefficient = loadCoefficient;
    }

    public double getLoadCoefficient() {
        return loadCoefficient;
    }
}
