import Evgeni4.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class DeliveryCalcTest {

    @Test
    @DisplayName("Минимальная стоимость применяется, если итоговая цена меньше MIN_PRICE")
    @Tag("min-price")
    void minPriceIfPriceLess() {
        Cargo cargo = new Cargo(SizeCategory.SMALL, false);
        double price = DeliveryCalculator.calculatePrice(5, cargo, ServiceLoadLevel.LOW);

        Assertions.assertEquals(400.0, price, 0.0001);
    }

    @Test
    @DisplayName("Корректный рассчёт стоимости хрупкого большого груза в допустимом расстоянии")
    @Tag("positive")
    void calcFragileLarge() {
        Cargo cargo = new Cargo(SizeCategory.LARGE, true);
        double price = DeliveryCalculator.calculatePrice(10, cargo, ServiceLoadLevel.HIGH);

        Assertions.assertEquals(980.0, price, 0.0001);
    }

    @Test
    @DisplayName("Хрупкий груз не может быть доставлен дальше FRAGILE_MAX_DISTANCE")
    @Tag("negative")
    void exceptionFragiledistance() {
        Cargo cargo = new Cargo(SizeCategory.SMALL, true);
        DeliveryException dex = Assertions.assertThrows(DeliveryException.class, () -> DeliveryCalculator.calculatePrice(31, cargo, ServiceLoadLevel.LOW));

        Assertions.assertTrue(dex.getMessage().contains("Хрупкие грузы доставляются до"));
    }

    @Test
    @DisplayName("Расстояние должно быть больше 0")
    @Tag("negative")
    void exceptionDistanceNotZero() {
        Cargo cargo = new Cargo(SizeCategory.SMALL, false);
        Assertions.assertThrows(DeliveryException.class, () -> DeliveryCalculator.calculatePrice(0, cargo, ServiceLoadLevel.MEDIUM));
    }

    @Test
    @DisplayName("Груз не может быть null")
    @Tag("negative")
    void exceptionCargoIsNull() {
        Assertions.assertThrows(DeliveryException.class, () -> DeliveryCalculator.calculatePrice(10, null, ServiceLoadLevel.LOW));
    }

}
