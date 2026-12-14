/**
 * One line of an invoice: a product and the quantity ordered.
 */
public class LineItem
{
    private final Product product;
    private final int quantity;

    /**
     * Creates a line item.
     *
     * @param product  the product ordered
     * @param quantity how many units, which must be at least 1
     * @throws IllegalArgumentException if the quantity is less than 1
     */
    public LineItem(Product product, int quantity)
    {
        if (quantity < 1)
        {
            throw new IllegalArgumentException("quantity must be at least 1 but was " + quantity);
        }
        this.product = product;
        this.quantity = quantity;
    }

    /** @return the product on this line */
    public Product getProduct()
    {
        return product;
    }

    /** @return the quantity ordered */
    public int getQuantity()
    {
        return quantity;
    }

    /** @return the total for this line: unit price times quantity */
    public double getTotal()
    {
        return product.getPrice() * quantity;
    }

    /**
     * Formats the line as a row of the invoice: description, price, quantity and total
     * in fixed-width columns (see {@link Invoice#format()}).
     *
     * @return the formatted line, without a line break
     */
    public String format()
    {
        String description = product.getName();
        if (description.length() > Invoice.DESCRIPTION_WIDTH - 1)
        {
            description = description.substring(0, Invoice.DESCRIPTION_WIDTH - 2) + "~";
        }
        return String.format("%-" + Invoice.DESCRIPTION_WIDTH + "s%10.2f%6d%12.2f",
                description, product.getPrice(), quantity, getTotal());
    }
}
