import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class NumberUtilsTest {
    NumberUtils utils = new NumberUtils();

    @Test
    public void testNullArray() { assertEquals(-1, utils.sumPositives(null)); }

    @Test
    public void testEmptyArray() { assertEquals(-1, utils.sumPositives(new int[]{})); }

    @Test
    public void testAllNegatives() { assertEquals(0, utils.sumPositives(new int[]{-1, -2, -3})); }

    @Test
    public void testAllPositives() { assertEquals(6, utils.sumPositives(new int[]{1, 2, 3})); }

    @Test
    public void testMixedArray() { assertEquals(30, utils.sumPositives(new int[]{-5, 10, -2, 20})); }
}
