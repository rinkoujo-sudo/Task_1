package praktikum;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DatabaseTest {

    @Test
    public void testAvailableBuns() {
        Database db = new Database();
        List<Bun> buns = db.availableBuns();

        assertNotNull(buns);
        assertFalse(buns.isEmpty());
        assertEquals(3, buns.size()); // В базе 3 булки
    }

    @Test
    public void testAvailableIngredients() {
        Database db = new Database();
        List<Ingredient> ingredients = db.availableIngredients();

        assertNotNull(ingredients);
        assertFalse(ingredients.isEmpty());
        assertEquals(6, ingredients.size()); // 3 соуса + 3 начинки
    }
}