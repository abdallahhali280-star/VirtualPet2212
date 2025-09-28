/**
 * The class for a FoodItem, it extendes Item.
 * @author Ryan Hunter 
 */
public class FoodItem extends Item {
    private int fullnessBoost;

    /**
     * The constructor for FoodItem, it defines a new FoodItem.
     * 
     * @param name The name of the FoodItem.
     * @param description The FoodItem's description.
     * @param price The FoodItem's price.
     * @param quantity The FoodItem's quantity.
     * @param fullnessBoost The FoodItem's bullness boost amount.
     */
    public FoodItem(String name, String description, int price, int quantity, int fullnessBoost) {
        super(name, description, price, quantity);
        this.fullnessBoost = fullnessBoost;
    }

    /**
     * Gets the fullness bost.
     * @return The boost to fullness.
     */
    public int getFullnessBoost() {
        return this.fullnessBoost;
    }

}
