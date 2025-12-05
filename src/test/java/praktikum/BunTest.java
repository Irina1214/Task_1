package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Тестирование класса булочки для бургера.
 *
 * @author Irina_Zakiriva
 */
class BunTest {

    @Test
    @DisplayName("Получение имени булочки")
    void getNameShouldReturnCorrectName() {
        Bun bun = new Bun("Черная булочка", 100);
        assertEquals("Черная булочка", bun.getName());
    }

    @Test
    @DisplayName("Получение цены булочки")
    void getPriceShouldReturnCorrectPrice() {
        Bun bun = new Bun("Красная булочка", 300);
        assertEquals(300, bun.getPrice());
    }
}
