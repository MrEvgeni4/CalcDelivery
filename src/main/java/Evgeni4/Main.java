package Evgeni4;

public class Main {
    public static void main(String[] args) {
        try {
            Cargo cargo = new Cargo(SizeCategory.SMALL, true);
            double price = DeliveryCalculator.calculatePrice(29, cargo, ServiceLoadLevel.LOW);
            System.out.println("Итоговая стоимость доставки: " + price);
        } catch (DeliveryException e) {
            System.out.println("Ошибка расчёта: " + e.getMessage());
        }

    }
}