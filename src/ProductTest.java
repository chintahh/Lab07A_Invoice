import org.junit.Test;
import static org.junit.Assert.*;

public class ProductTest
{
    @Test
    public void testConstructorAndGetters()
    {
        Product p = new Product("Toaster", 29.95);
        assertEquals("Toaster", p.getName());
        assertEquals(29.95, p.getPrice(), 0.0001);
    }

    @Test
    public void testZeroPriceAllowed()
    {
        assertEquals(0.0, new Product("Free sample", 0).getPrice(), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativePriceRejected()
    {
        new Product("Bad", -0.01);
    }
}
