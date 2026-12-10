package praktikum;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class PraktikumTest {
    @Test
    public void testMain() {
        assertDoesNotThrow(() -> Praktikum.main(new String[]{}));
    }
}