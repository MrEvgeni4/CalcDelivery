package Evgeni4;

public enum SizeCategory {
    SMALL(100.0),
    LARGE(200.0);


    private final double price;

    SizeCategory(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
