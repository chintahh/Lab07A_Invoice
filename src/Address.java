/**
 * A mailing address: who it is for, the street, and the city, state and zip.
 */
public class Address
{
    private final String name;
    private final String street;
    private final String city;
    private final String state;
    private final String zip;

    /**
     * Creates an address.
     *
     * @param name   the person or company name
     * @param street the street line
     * @param city   the city
     * @param state  the state abbreviation
     * @param zip    the zip code
     */
    public Address(String name, String street, String city, String state, String zip)
    {
        this.name = name;
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    /** @return the person or company name */
    public String getName() { return name; }

    /** @return the street line */
    public String getStreet() { return street; }

    /** @return the city */
    public String getCity() { return city; }

    /** @return the state */
    public String getState() { return state; }

    /** @return the zip code */
    public String getZip() { return zip; }

    /** @return true if every part of the address has been filled in */
    public boolean isComplete()
    {
        return !name.isBlank() && !street.isBlank() && !city.isBlank()
                && !state.isBlank() && !zip.isBlank();
    }

    /**
     * Formats the address as up to three lines: name, street, then "city, state zip".
     * Parts that are empty are left out.
     *
     * @return the address text; each line ends with a line break
     */
    public String format()
    {
        StringBuilder sb = new StringBuilder();
        if (!name.isBlank()) sb.append(name).append('\n');
        if (!street.isBlank()) sb.append(street).append('\n');

        StringBuilder cityLine = new StringBuilder(city);
        if (!state.isBlank())
        {
            cityLine.append(cityLine.length() > 0 ? ", " : "").append(state);
        }
        if (!zip.isBlank())
        {
            cityLine.append(cityLine.length() > 0 ? " " : "").append(zip);
        }
        if (cityLine.length() > 0) sb.append(cityLine).append('\n');
        return sb.toString();
    }
}
