import org.junit.Test;
import static org.junit.Assert.*;

public class LineItemTest
{
    @Test
    public void testConstructorAndGetters()
    {
        Product toaster = new Product("Toaster", 29.95);
        LineItem item = new LineItem(toaster, 3);
        assertSame(toaster, item.getProduct());
        assertEquals(3, item.getQuantity());
    }

    @Test
    public void testTotalIsPriceTimesQuantity()
    {
        assertEquals(89.85, new LineItem(new Product("Toaster", 29.95), 3).getTotal(), 0.0001);
        assertEquals(24.95, new LineItem(new Product("Hair dryer", 24.95), 1).getTotal(), 0.0001);
        assertEquals(39.98, new LineItem(new Product("Car vacuum", 19.99), 2).getTotal(), 0.0001);
    }

    @Test
    public void testFormat()
    {
        String line = new LineItem(new Product("Toaster", 29.95), 3).format();
        assertEquals("Toaster                              29.95     3       89.85", line);
    }

    @Test
    public void testFormatShortensLongDescription()
    {
        String line = new LineItem(new Product("A very very long product description here", 1.0), 1).format();
        assertEquals(Invoice.DESCRIPTION_WIDTH + 10 + 6 + 12, line.length());
        assertTrue(line.startsWith("A very very long product descr~"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZeroQuantityRejected()
    {
        new LineItem(new Product("Toaster", 29.95), 0);
    }
}
