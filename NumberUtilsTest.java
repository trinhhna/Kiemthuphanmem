import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class NumberUtilsTest {
    NumberUtils utils = new NumberUtils();

    @Test
    public void testNullArray() {
        assertEquals(-1, utils.sumPositives(null));
    }

    @Test
    public void testMixedArray() {
        int[] arr = {-5, 10, -2, 20};
        assertEquals(30, utils.sumPositives(arr));
    }
}
