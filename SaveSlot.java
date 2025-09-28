import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

/**
 * The SaveSlot class, it defines how save slots work
 * @author Ryan Hunter, Abdullahi Ahmed
 */
public class SaveSlot{

    private Pet pet;
    private int score;
    private int coins;
    private Inventory inventory; 

    /**
     * The constructor for a new game saveslot
     * @param petName The name of the pet
     * @param petType The type of the pet
     */
    public SaveSlot(PetType petType, String petName) {
        this.pet = new Pet(petType, petName);
        this.inventory = new Inventory();
        this.score = 0;
        this.coins = 0;
        System.out.println("SaveSlot: Created new slot for Pet '" + petName + "'.");
    }

    /**
     * The constructor for an existing save slot
     * @param pet The pet
     * @param inventory The save slot's inventory
     * @param score The save slot's score
     * @param coins The save slot's coin count
     */
    public SaveSlot(Pet pet, Inventory inventory, int score, int coins) {
        this.pet = pet;
        this.inventory = inventory;
        this.score = score;
        this.coins = coins;
        System.out.println("SaveSlot: Loaded slot for Pet '" + pet.getName() + "'.");
    }

    /**
     * The constructor for a new game saveslot
     * @param filePath the filepath
     */
     public SaveSlot(String filePath) {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(filePath)) {
            SaveSlot loaded = gson.fromJson(reader, SaveSlot.class);
            this.pet = loaded.pet;
            this.inventory = loaded.inventory;
            this.score = loaded.score;
            this.coins = loaded.coins;
            System.out.println("SaveSlot: Loaded from " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Getter for the pet.
     * @return the saveslot's pet.  
     */
    public Pet getPet() {
        return this.pet;
    }

    /**
     *Getter for the inventory.
     * @return the saveslot's inventory.
     */
    public Inventory getInventory() {
        return this.inventory;
    }

    /**
     * Getter for the current score.
     * @return the score.
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Getter for the current number of coins.
     * @return the number of coins.
     */
    public int getCoins() {
        return this.coins;
    }

    /**
     * Setter for score.
     * @param score The new score.
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Setter for coins.
     * @param coins The new number of coins. 
     */
    public void setCoins(int coins) {
        this.coins = coins;
    }

    /**
     * Saves the current SaveSlot object to a JSON file at the specified file path.
     * Uses Gson to serialize the SaveSlot including its Pet, Inventory, coins, and score.
     *
     * @param filePath The path to the file where the SaveSlot should be saved (e.g., "save1.json").
     */
    public void saveToFile(String filePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(this, writer);
            System.out.println("SaveSlot: Saved to " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}