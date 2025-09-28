import java.util.ArrayList;
import java.util.List;

/**
 * The inventory class, it represents a player's inventory on a specific save slot
 * @author Ryan Hunter
 */
public class Inventory {
    private List<Item> items;

    /**
     * The constructor for inventory
     * @return an ArrayList of their items
     */
    public Inventory() {
        this.items = new ArrayList<>();
    }

    /**
     * Gets the items in the inventory.
     * @return The items in the inventory.
     */
    public List<Item> getItems() {
        return this.items;
    }

    public Item findItemByName(String name) {
        for (Item item : this.items) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return null; // Item not found
    }

    /**
     * The addItem function.
     * <p> Adds an item to the inventory, prints a string with the item added, if item already in inventory changes quantity, if not adds to inventory.
     * @param item The item we are adding
     */
    public void addItem(Item item) {
        boolean found = false;
        for (Item existingItem : this.items) {
            if (existingItem.equals(item)) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                found = true;
                System.out.println("Inventory: Added " + item.getQuantity() + "x " + item.getName() + " (now " + existingItem.getQuantity() + ")");
                break;
            }
        }

        // If not found already
        if (!found) {
            this.items.add(item);
            System.out.println("Inventory: Added " + item.getQuantity() + "x " + item.getName());
        }
    }

    /**
     * The remove item Function, removes an item if only one, if more than one, lowers quantity
     * @param item The item to remove
     * @return true if item removed false otherwise
     */
    public boolean removeItem(Item item) {
        for (Item existingItem : this.items) {
            if (existingItem.equals(item)) {
                if (existingItem.getQuantity() >= item.getQuantity()) {
                    existingItem.setQuantity(existingItem.getQuantity() - item.getQuantity());
                    System.out.println("Inventory: Removed " + item.getQuantity() + "x " + item.getName() + " (now " + existingItem.getQuantity() + ")");
                    return true;
                } else {
                    System.out.println("Inventory: Not enough " + item.getName() + " to remove " + item.getQuantity() + "x");
                    return false;
                }
            }
        }
        System.out.println("Inventory errror: Item " + item.getName() + " not found");
        return false;
    }
}