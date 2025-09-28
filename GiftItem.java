/**
 * The class for a GiftItem, it extendes Item
 * @author Ryan Hunter 
 */
public class GiftItem extends Item {
    private int happinessBoost;

    /**
     * The constructor for the GiftItem Class
     * 
     * @param name The name of the GiftItem
     * @param description The GiftItem's description
     * @param price The price of one of this GiftItem
     * @param quantity The quantity we have of this GiftItem
     * @param happinessBoost the amount that this GiftItem boosts happiness
     */
    public GiftItem(String name, String description, int price, int quantity, int happinessBoost) {
        super(name, description, price, quantity);
        this.happinessBoost = happinessBoost;
    }

    /**
     * Gets happiness boost
     * @return the boost to happiness.
     */
    public int getHappinessBoost() {
        return this.happinessBoost;
    }
}