import java.util.ArrayList;
import java.util.List;

/**
 * The shop class, manages the shop that the player can use.
 * @author Ryan Hunter 
 */
public class Shop{

    private List<Item> availableItems;

    /**
     * The constructor for shop, creates an ArrayList of available items.
     */
    public Shop() {
        this.availableItems = new ArrayList<>();
        initialiseStock();
    }

    /**
     * Has the available items from the shop, to put items in the game, put them here.
     */
    private void initialiseStock() {
        this.availableItems.add(new Item("Sword - $10", "Lame sword", 10, 1));
        this.availableItems.add(new Item("Cardboard Sword - $5", "Sick-as-floppy sword", 5, 1));
        this.availableItems.add(new FoodItem("Soup - $2", "Bad, unchunky-soup", 2, 1, 5));
        this.availableItems.add(new FoodItem("Water - $1", "Do you not like, know water?", 1, 1, 0));
        this.availableItems.add(new FoodItem("Beef Tartare - $8", "For bad people!", 8, 1, 10000));
        this.availableItems.add(new GiftItem("Hearty- back-pat - $4", "To be deployed as needed", 4, 1, 15));
        this.availableItems.add(new GiftItem("Something stolen - $6", "An item the shopkeeper took from another player at random.", 6, 1, 50));
        this.availableItems.add(new GiftItem("Cardboard box - $8", "For the discerning stealth archer", 8, 1, 150));
        System.out.println("Shop: Initialised with " + this.availableItems.size() + " item types.");
    }

    /**
     * Gets the items available from the shop.
     * @return the items available from the shop.
     */
    public List<Item> getAvailableItems() {
        return this.availableItems;
    }
    
    /**
     * This lets a user purchase an item from the shop
     * @param requestedItem The item they want.
     * @param saveSlot The saveslot where they are shopping.
     */
    public void purchaseItem(Item requestedItem, SaveSlot saveSlot){
        Item lookupItem = null;
        for (Item item : this.availableItems) {
            if (requestedItem.equals(item)) {
                lookupItem = item;
                break;
            }
        }

        if (lookupItem == null) {
            System.out.println("Shop Error: Item '" + requestedItem.getName() + "' not sold here.");
            return;
        }

        if (lookupItem.getQuantity() < requestedItem.getQuantity()) {
            System.out.println("Shop Error: Not enough '" + requestedItem.getName() + "' in stock; only '" + lookupItem.getQuantity() + "' in stock.");
            return;
        }

        int totalCost = lookupItem.getPrice() * requestedItem.getQuantity();
        System.out.println("Shop: Attempting to purchase " + requestedItem.getQuantity() + " '" + requestedItem.getName() + "' for " + totalCost + " coins.");

        if (saveSlot.getCoins() >= totalCost) {
            saveSlot.setCoins(saveSlot.getCoins() - totalCost);
            //lookupItem.setQuantity(lookupItem.getQuantity() - requestedItem.getQuantity());
            System.out.println("Shop: Purchase successful; " + saveSlot.getCoins() + " coins remaining.");
            System.out.println("Shop: " + lookupItem.getQuantity() + " '" + lookupItem.getName() + "' remaining in stock.");

            Item purchasedItemInstance;
            if (lookupItem instanceof FoodItem) {
                purchasedItemInstance = new FoodItem(lookupItem.getName(), lookupItem.getDescription(), lookupItem.getPrice(), requestedItem.getQuantity(), ((FoodItem) lookupItem).getFullnessBoost());
            }
            else if (lookupItem instanceof GiftItem) {
                purchasedItemInstance = new GiftItem(lookupItem.getName(), lookupItem.getDescription(), lookupItem.getPrice(), requestedItem.getQuantity(), ((GiftItem) lookupItem).getHappinessBoost());
            }
            else {
                purchasedItemInstance = new Item(lookupItem.getName(), lookupItem.getDescription(), lookupItem.getPrice(), requestedItem.getQuantity());
            }

            saveSlot.getInventory().addItem(purchasedItemInstance);
            System.out.println("Shop: Purchased " + requestedItem.getQuantity() + "x " + requestedItem.getName() + " for " + totalCost + " coins.");
            System.out.println("Shop: Remaining stock for " + lookupItem.getName() + ": " + lookupItem.getQuantity());
            
            // Maybe make it so if any item in shopkeep's inventory reaches quantity 0, remove it
            // Someone else do  this I promise its easy

        }
        else {
            System.out.println("Shop Error: Not enough coins to purchase " + requestedItem.getQuantity() + " '" + requestedItem.getName() + "'; " + saveSlot.getCoins() + " coins remaining.");
        }

        
    }

}