/**
 * A product that can be sold: a description and a unit price.
 */
public class Product
{
    private final String name;
    private final double price;

    /**
     * Creates a product.
     *
     * @param name  the product description, for example "Toaster"
     * @param price the unit price, which must not be negative
     * @throws IllegalArgumentException if the price is negative
     */
    public Product(String name, double price)
    {
        if (price < 0)
        {
            throw new IllegalArgumentException("price must not be negative but was " + price);
        }
        this.name = name;
        this.price = price;
    }

    /** @return the product description */
    public String getName()
    {
        return name;
    }

    /** @return the unit price */
    public double getPrice()
    {
        return price;
    }
}
