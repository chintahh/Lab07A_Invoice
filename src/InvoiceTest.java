import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class InvoiceTest
{
    private Invoice invoice;

    @Before
    public void setUp()
    {
        invoice = new Invoice(new Address("Sam's Small Appliances", "100 Main Street", "Anytown", "CA", "98765"));
        invoice.add(new Product("Toaster", 29.95), 3);
        invoice.add(new Product("Hair dryer", 24.95), 1);
        invoice.add(new Product("Car vacuum", 19.99), 2);
    }

    @Test
    public void testAddAndItemCount()
    {
        assertEquals(3, invoice.getItemCount());
        assertEquals("Hair dryer", invoice.getItem(1).getProduct().getName());
    }

    @Test
    public void testAmountDueIsSumOfLineTotals()
    {
        assertEquals(154.78, invoice.getAmountDue(), 0.0001);
    }

    @Test
    public void testEmptyInvoiceAmountDueIsZero()
    {
        assertEquals(0.0, new Invoice(new Address("", "", "", "", "")).getAmountDue(), 0.0001);
    }

    @Test
    public void testClearItems()
    {
        invoice.clearItems();
        assertEquals(0, invoice.getItemCount());
        assertEquals(0.0, invoice.getAmountDue(), 0.0001);
    }

    @Test
    public void testSetBillingAddress()
    {
        Address other = new Address("Pat", "2 Elm", "Town", "OH", "45202");
        invoice.setBillingAddress(other);
        assertSame(other, invoice.getBillingAddress());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddRejectsBadQuantity()
    {
        invoice.add(new Product("Toaster", 29.95), 0);
    }

    @Test
    public void testFormat()
    {
        String expected =
                "                       I N V O I C E\n"
                + "\n"
                + "Sam's Small Appliances\n"
                + "100 Main Street\n"
                + "Anytown, CA 98765\n"
                + "\n"
                + "Description                          Price   Qty       Total\n"
                + "------------------------------------------------------------\n"
                + "Toaster                              29.95     3       89.85\n"
                + "Hair dryer                           24.95     1       24.95\n"
                + "Car vacuum                           19.99     2       39.98\n"
                + "------------------------------------------------------------\n"
                + "AMOUNT DUE: $154.78\n";
        assertEquals(expected.replace("\r", ""), invoice.format().replace("\r", ""));
    }
}
