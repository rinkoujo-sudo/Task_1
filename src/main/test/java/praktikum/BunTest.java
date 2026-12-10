package praktikum;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    @Test
    public void testBunName() {
        // Создаем булочку с названием "Космическая"
        Bun bun = new Bun("Космическая", 100.0f);

        // Проверяем, что название сохранилось правильно
        assertEquals("Космическая", bun.getName(), "Название булочки должно совпадать");
    }

    @Test
    public void testBunPrice() {
        // Создаем булочку с ценой 150.5
        Bun bun = new Bun("Космическая", 150.5f);

        // Проверяем, что цена сохранилась правильно
        assertEquals(150.5f, bun.getPrice(), "Цена булочки должна совпадать");
    }
}