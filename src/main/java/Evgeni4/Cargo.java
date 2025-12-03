package Evgeni4;

public class Cargo {
    private final SizeCategory sizeCategory;
    private final boolean fragile;

    public Cargo(SizeCategory sizeCategory, boolean fragile) {
        if (sizeCategory == null) {
            throw new IllegalArgumentException("sizeCategory не может быть null");
        }
        this.sizeCategory = sizeCategory;
        this.fragile = fragile;
    }

    public SizeCategory getSizeCategory() {
        return sizeCategory;
    }

    public boolean isFragile() {
        return fragile;
    }

    @Override
    public String toString() {
        return "Cargo{" +
                "sizeCategory=" + sizeCategory +
                ", fragile=" + fragile +
                '}';
    }
}
