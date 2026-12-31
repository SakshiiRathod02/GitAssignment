import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.*;

public class addTest {

    @Test
    public void testAddNumbers() {
        assertEquals(5, add.add_numbers(2, 3));
        assertEquals(-1, add.add_numbers(-2, 1));
        assertEquals(10, add.add_numbers(7, 3));
    }
}
