package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class IngredientTest {

    // Параметризация по названиям
    @ParameterizedTest
    @ValueSource(strings = {"Сыр", "Котлета", "Соус"})
    public void testIngredientName(String name) {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, name, 50.0f);
        assertEquals(name, ingredient.getName());
    }

    // Параметризация по типам (SAUCE, FILLING)
    @ParameterizedTest
    @EnumSource(IngredientType.class)
    public void testIngredientType(IngredientType type) {
        Ingredient ingredient = new Ingredient(type, "Тестовый", 50.0f);
        assertEquals(type, ingredient.getType());
    }

    @Test
    public void testIngredientPrice() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "Кетчуп", 99.9f);
        assertEquals(99.9f, ingredient.getPrice(), 0.01f);
    }
}