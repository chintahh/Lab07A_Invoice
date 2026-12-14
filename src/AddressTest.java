import org.junit.Test;
import static org.junit.Assert.*;

public class AddressTest
{
    @Test
    public void testConstructorAndGetters()
    {
        Address a = new Address("Sam's Small Appliances", "100 Main Street", "Anytown", "CA", "98765");
        assertEquals("Sam's Small Appliances", a.getName());
        assertEquals("100 Main Street", a.getStreet());
        assertEquals("Anytown", a.getCity());
        assertEquals("CA", a.getState());
        assertEquals("98765", a.getZip());
    }

    @Test
    public void testFormat()
    {
        Address a = new Address("Sam's Small Appliances", "100 Main Street", "Anytown", "CA", "98765");
        assertEquals("Sam's Small Appliances\n100 Main Street\nAnytown, CA 98765\n", a.format());
    }

    @Test
    public void testFormatLeavesOutEmptyParts()
    {
        assertEquals("", new Address("", "", "", "", "").format());
        assertEquals("Sam\n", new Address("Sam", "", "", "", "").format());
        assertEquals("Anytown\n", new Address("", "", "Anytown", "", "").format());
        assertEquals("CA 98765\n", new Address("", "", "", "CA", "98765").format());
    }

    @Test
    public void testIsComplete()
    {
        assertTrue(new Address("Sam", "1 Main", "Anytown", "CA", "98765").isComplete());
        assertFalse(new Address("Sam", "1 Main", "Anytown", "CA", " ").isComplete());
        assertFalse(new Address("", "", "", "", "").isComplete());
    }
}
