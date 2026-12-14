import java.util.ArrayList;

/**
 * An invoice: a billing address and a list of line items. Knows the amount due and can
 * format itself as text for display.
 */
public class Invoice
{
    /** Width of the description column in the formatted invoice. */
    public static final int DESCRIPTION_WIDTH = 32;
    private static final int LINE_WIDTH = DESCRIPTION_WIDTH + 10 + 6 + 12;

    private Address billingAddress;
    private final ArrayList<LineItem> items = new ArrayList<>();

    /**
     * Creates an empty invoice.
     *
     * @param billingAddress who the invoice is for
     */
    public Invoice(Address billingAddress)
    {
        this.billingAddress = billingAddress;
    }

    /** @return the billing address */
    public Address getBillingAddress()
    {
        return billingAddress;
    }

    /** @param billingAddress the new billing address */
    public void setBillingAddress(Address billingAddress)
    {
        this.billingAddress = billingAddress;
    }

    /**
     * Adds a line item to the invoice.
     *
     * @param product  the product ordered
     * @param quantity how many units, at least 1
     * @throws IllegalArgumentException if the quantity is less than 1
     */
    public void add(Product product, int quantity)
    {
        items.add(new LineItem(product, quantity));
    }

    /** @return the number of line items */
    public int getItemCount()
    {
        return items.size();
    }

    /**
     * @param index the position of the line item (0 is the first one added)
     * @return the line item at that position
     */
    public LineItem getItem(int index)
    {
        return items.get(index);
    }

    /** Removes every line item (the address is kept). */
    public void clearItems()
    {
        items.clear();
    }

    /** @return the sum of all the line item totals (0 for an empty invoice) */
    public double getAmountDue()
    {
        double amountDue = 0;
        for (LineItem item : items)
        {
            amountDue += item.getTotal();
        }
        return amountDue;
    }

    /**
     * Formats the whole invoice: title, address, a column heading, every line item and the
     * amount due.
     *
     * @return the invoice text
     */
    public String format()
    {
        StringBuilder sb = new StringBuilder();
        String title = "I N V O I C E";
        sb.append(" ".repeat((LINE_WIDTH - title.length()) / 2)).append(title).append("\n\n");
        sb.append(billingAddress.format()).append('\n');
        sb.append(String.format("%-" + DESCRIPTION_WIDTH + "s%10s%6s%12s%n", "Description", "Price", "Qty", "Total"));
        sb.append("-".repeat(LINE_WIDTH)).append('\n');
        for (LineItem item : items)
        {
            sb.append(item.format()).append('\n');
        }
        sb.append("-".repeat(LINE_WIDTH)).append('\n');
        sb.append(String.format("AMOUNT DUE: $%.2f%n", getAmountDue()));
        return sb.toString();
    }
}
