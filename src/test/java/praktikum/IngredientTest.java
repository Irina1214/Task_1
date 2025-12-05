package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
/**
 * Тестирование класса ингредиента (начинка или соус).
 *
 * @author Irina_Zakirova
 */
class IngredientTest {

    @Test
    @DisplayName("Тип ингредиента SAUCE устанавливается корректно")
    void getTypeSauceIsSetCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "hot sauce", 100.0f);
        assertEquals(IngredientType.SAUCE, ingredient.getType());
    }

    @Test
    @DisplayName("Тип ингредиента FILLING устанавливается корректно")
    void getTypeFillingIsSetCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "cutlet", 100.0f);
        assertEquals(IngredientType.FILLING, ingredient.getType());
    }

    @Test
    @DisplayName("Название ингредиента устанавливается корректно")
    void getNameIngredientIsSetCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "sour cream", 200.0f);
        assertEquals("sour cream", ingredient.getName());
    }

    @Test
    @DisplayName("Пустое название устанавливается корректно")
    void getNameEmptyIsSetCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "", 50.0f);
        assertEquals("", ingredient.getName());
    }

    @Test
    @DisplayName("Положительная цена устанавливается корректно")
    void getPricePositiveIsSetCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "dinosaur", 200.0f);
        assertEquals(200.0f, ingredient.getPrice(), 0.001f);
    }

    @Test
    @DisplayName("Нулевая цена устанавливается корректно")
    void getPriceZeroIsSetCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "free sauce", 0.0f);
        assertEquals(0.0f, ingredient.getPrice(), 0.001f);
    }

    @Test
    @DisplayName("Отрицательная цена устанавливается корректно")
    void getPriceNegativeIsSetCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "discount", -10.0f);
        assertEquals(-10.0f, ingredient.getPrice(), 0.001f);
    }
}