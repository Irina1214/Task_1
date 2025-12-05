package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BurgerTest {

    private Burger burger;

    @Mock
    Bun bunMock;
    @Mock
    Ingredient ingredientMock;
    @Mock
    Ingredient anotherIngredientMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
    }

    @Test
    @DisplayName("Установка булочки")
    void setBunsShouldStoreBunReference() {
        burger.setBuns(bunMock);
        assertSame(bunMock, burger.bun);
    }

    @Test
    @DisplayName("Добавление ингредиента в список")
    void addIngredientShouldAddToIngredientsList() {
        burger.addIngredient(ingredientMock);
        assertTrue(burger.ingredients.contains(ingredientMock));
    }

    @Test
    @DisplayName("Уданеие ингредиента из списка")
    void removeIngredientShouldRemoveFromList() {
        burger.addIngredient(ingredientMock);
        burger.removeIngredient(0);
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    @DisplayName("Изменение порядка ингредиентов в списке")
    void moveIngredientShouldChangeOrder() {
        burger.addIngredient(ingredientMock);
        burger.addIngredient(anotherIngredientMock);
        burger.moveIngredient(0, 1);
        assertSame(ingredientMock, burger.ingredients.get(1));
    }

    @Test
    @DisplayName("getPrice вызывает getPrice у булочки")
    void getPriceShouldCallBunGetPrice() {
        burger.setBuns(bunMock);
        burger.getPrice();
        verify(bunMock).getPrice();
    }

    @Test
    @DisplayName("getPrice вызывает getPrice у ингредиентов")
    void getPriceShouldCallIngredientGetPrice() {
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);
        burger.getPrice();
        verify(ingredientMock).getPrice();
    }

    @ParameterizedTest
    @CsvSource({"100,200", "50,100", "0,0"})
    @DisplayName("Цена бургера без ингредиентов")
    void getPriceShouldReturnCorrectPriceWithoutIngredients(float bunPrice, float expected) {
        burger.setBuns(bunMock);
        when(bunMock.getPrice()).thenReturn(bunPrice);
        assertEquals(expected, burger.getPrice());
    }

    @Test
    @DisplayName("Цена бургера с ингредиентами")
    void getPriceShouldAddIngredientPrices() {
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);
        when(bunMock.getPrice()).thenReturn(100.0f);
        when(ingredientMock.getPrice()).thenReturn(50.0f);
        assertEquals(250.0f, burger.getPrice());
    }

    @Test
    @DisplayName("Рецепт содержит название булочки")
    void getReceiptShouldIncludeBunName() {
        burger.setBuns(bunMock);
        when(bunMock.getName()).thenReturn("black bun");
        when(bunMock.getPrice()).thenReturn(100.0f);
        assertTrue(burger.getReceipt().contains("black bun"));
    }

    @Test
    @DisplayName("Рецепт содержит ингредиенты")
    void getReceiptShouldIncludeIngredients() {
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);
        when(bunMock.getName()).thenReturn("bun");
        when(bunMock.getPrice()).thenReturn(100.0f);
        when(ingredientMock.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredientMock.getName()).thenReturn("sauce");
        assertTrue(burger.getReceipt().contains("sauce sauce"));
    }

    @Test
    @DisplayName("Рецепт содержит общую цену")
    void getReceiptShouldIncludeTotalPrice() {
        burger.setBuns(bunMock);
        when(bunMock.getName()).thenReturn("bun");
        when(bunMock.getPrice()).thenReturn(100.0f);
        assertTrue(burger.getReceipt().contains("Price: 200,000000"));
    }
}