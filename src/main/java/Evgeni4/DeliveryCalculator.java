package Evgeni4;

public class DeliveryCalculator {
    private static final double FRAGILE_MAX_DISTANCE = 30.0;
    private static final double MIN_PRICE = 400.0;


    public static double calculatePrice(double distance, Cargo cargo, ServiceLoadLevel loadCoefficient) throws DeliveryException {
        if (cargo == null) {
            throw new DeliveryException("груз не указан");
        }
        if (distance <= 0.0) {
            throw new DeliveryException("Расстояние должно быть больше 0");
        }
        if(cargo.isFragile() && distance >= FRAGILE_MAX_DISTANCE) {
            throw new DeliveryException("Хрупкие грузы доставляются до " + FRAGILE_MAX_DISTANCE + " км");
        }
        double price = 0.0;

        if (distance < 2.0) {
            price += 50.0;
        } else if (distance < 10.0) {
            price += 100.0;
        } else if (distance < 30.0) {
            price += 200.0;
        } else {
            price += 300.0;
        }


        if (cargo.isFragile()) {
            price += 300.0;
        }

        price += cargo.getSizeCategory().getPrice();

        price *= loadCoefficient.getLoadCoefficient();

        if(price < MIN_PRICE) {
          price = MIN_PRICE;
        }
        return price;


    }

}
