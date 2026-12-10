package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient;

    @Test
    public void testBurgerPriceWithMockBunAndIngredient() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockIngredient.getPrice()).thenReturn(50.0f);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        assertEquals(250.0f, burger.getPrice(), 0.01f);

        verify(mockBun, times(1)).getPrice();
        verify(mockIngredient, times(1)).getPrice();
    }

    @Test
    public void testBurgerPriceWithOnlyBun() {
        when(mockBun.getPrice()).thenReturn(100.0f);

        Burger burger = new Burger();
        burger.setBuns(mockBun);

        assertEquals(200.0f, burger.getPrice(), 0.01f);
    }

    @Test
    public void testGetReceipt() {
        when(mockBun.getName()).thenReturn("Космическая");
        when(mockBun.getPrice()).thenReturn(100.0f);

        when(mockIngredient.getName()).thenReturn("Котлета");
        when(mockIngredient.getType()).thenReturn(IngredientType.FILLING);
        when(mockIngredient.getPrice()).thenReturn(50.0f);

        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        String receipt = burger.getReceipt();
        assertTrue(receipt.contains("Космическая"));
        assertTrue(receipt.contains("Котлета"));
        assertTrue(receipt.contains("250"));
    }

    @Test
    public void testRemoveIngredient() {
        Ingredient ing1 = new Ingredient(IngredientType.SAUCE, "Соус", 10.0f);
        Burger burger = new Burger();
        burger.addIngredient(ing1);

        burger.removeIngredient(0);

        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void testMoveIngredient() {
        Ingredient ing1 = new Ingredient(IngredientType.SAUCE, "Соус", 10.0f);
        Ingredient ing2 = new Ingredient(IngredientType.FILLING, "Мясо", 20.0f);
        Burger burger = new Burger();
        burger.addIngredient(ing1);
        burger.addIngredient(ing2);

        burger.moveIngredient(0, 1);

        assertEquals(ing2, burger.ingredients.get(0));
        assertEquals(ing1, burger.ingredients.get(1));
    }
}