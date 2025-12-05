package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
/**
 * Тестирование класса перечисления типов ингредиентов.
 *
 * @author Irina_Zakirova
 */
class IngredientTypeTest {
    @ParameterizedTest
    @ValueSource(strings = {"SAUCE", "FILLING"})
    @DisplayName("valueOf корректно работает для каждого значения")
    void valueOfWorksForEachValue(String enumName) {
        IngredientType type = IngredientType.valueOf(enumName);
        assertEquals(enumName, type.name());
    }

    @Test
    @DisplayName("SAUCE существует как значение enum")
    void sauceExistsAsEnumValue() {
        assertNotNull(IngredientType.SAUCE);
    }

    @Test
    @DisplayName("FILLING существует как значение enum")
    void fillingExistsAsEnumValue() {
        assertNotNull(IngredientType.FILLING);
    }

    @Test
    @DisplayName("Всего два значения в ENUM IngredientType")
    void totalEnumValuesIsTwo() {
        assertEquals(2, IngredientType.values().length);
    }
}