import Evgeni4.Cargo;
import Evgeni4.SizeCategory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class CargoTest {

    @Test
    @DisplayName("У груза корректные поля")
    @Tag("positive")
    void createCargoCorrect() {
        Cargo cargo = new Cargo(SizeCategory.SMALL, true);
        Assertions.assertEquals(SizeCategory.SMALL, cargo.getSizeCategory());
        Assertions.assertTrue(cargo.isFragile());
    }

    @Test
    @DisplayName("sizeCategory не может быть null")
    @Tag("exception")
    void exceptionSizeCategoryIsNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Cargo(null, true));
    }

    @Test
    @DisplayName("toString() возвращает осмысленное описание")
    @Tag("positive")
    void cargoToStringOk() {
        Cargo cargo = new Cargo(SizeCategory.LARGE, false);
        String text = cargo.toString();

        Assertions.assertTrue(text.contains("LARGE"));
        Assertions.assertTrue(text.contains("fragile=false"));
    }

}
