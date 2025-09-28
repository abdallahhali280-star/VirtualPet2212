import java.util.Objects;

/**
 * The class for an individual item
 * @author Ryan Hunter
 */
public class Item {

    // Defining Item's attributes
    private String name;
    private String description;
    private int quantity;
    private int price;
    private String type;

    /**
     * Constructor for the item class, describes what an item has.
     * 
     * @param name The name of the item
     * @param description The item's description
     * @param price The price of one of this item
     * @param quantity The quantity we have of this item
    */
    public Item(String name, String description, int price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.type = type;
    }

    /**
     * Gets name.
     * @return the name
     */
    public String getName() { return name; }
    /**
     * Gets the description.
     * @return the description
     */
    public String getDescription() { return description; }
    /**
     * Gets the quanitiy.
     * @return the quantity
     */
    public int getQuantity() { return quantity; }
    /**
     * Gets the price.
     * @return the price
     */
    public int getPrice() { return price; }

    /**
     * Sets the item name.
     * @param name the new name.
     */
    public void setName(String name) { this.name = name; }
    /**
     * Sets the item decription. 
     * @param description the new description.
     */
    public void setDescription(String description) { this.description = description; }
    /**
     * Sets the item quanitity.
     * @param quantity the new quantitiy
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }
    /**
     * Sets the item price.
     * @param price the new price
     */
    public void setPrice(int price) { this.price = price; }
    
    @Override
    /**
     * Returns a string representation of our item.
     * @return a string with the item name, description, price, and quantity.
     */
    public String toString() {
        return "Item\n\tName: " + name + "\n\tDescription: " + description + "\n\tPrice: " + price + "\n\tQuantity: " + quantity;
    }

    @Override
    /**
     * Checks equality of two items. 
     * @param obj the object to check equality on
     * @return true or false based on if description, name and price are the same
     */
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (!(obj instanceof Item)) return false;
        Item item = (Item) obj;
        return item.getName().equals(name) && item.getDescription().equals(description) && item.getPrice() == price;
    }
    
    public String getType() {
        return type;
    }


    @Override
    /**
     * Hashing the item so we can put as a key in hash table.
     * @return The hashed item. 
     */
    public int hashCode() {
        return Objects.hash(name, description, price);
    }

}