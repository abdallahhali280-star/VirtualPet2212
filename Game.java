
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The main game class, runs the game
 *
 * @author Ryan Hunter
 */
public class Game {
    private static Game instance;

    private List<SaveSlot> saveSlots;
    private Player player;
    private Shop shop;
    boolean isRunning = false;
    private int activeSlotIndex = -1;
    private Parent parent;

    private static Duration VET_COOLDOWN = Duration.ofHours(1);
    private static Duration PLAY_COOLDOWN = Duration.ofMinutes(5);

    /**
     * Starts the game
     */
    public void startGame() {
        if (isRunning) return;
        this.saveSlots = new ArrayList<>(3);
        for (int i = 0; i < 3; i++) {
            this.saveSlots.add(null);
        }
        this.player = new Player();
        this.shop = new Shop();
        System.out.println("Game initialized. Shop created. Parental settings loaded (default).");
        this.isRunning = true;
        this.parent = null; // Default to no parent
    }

    /**
     * Starts the game, loading all of the neccesary items
     * @param parent the parent of this session
     */
    public void startGame(Parent parent) {
        this.saveSlots = new ArrayList<>(3);
        for (int i = 0; i < 3; i++) {
            this.saveSlots.add(null);
        }
        this.player = new Player();
        this.shop = new Shop();
        System.out.println("Game initialized. Shop created. Parental settings loaded (default).");
        this.isRunning = true;
        this.parent = parent;
    }

    /**
     * Starts a new game
     * @param slotIndex The save slot index for our current save slot
     * @param petName The pet's name
     * @param petType The pet type
     */
    public void startNewGame(Parent parent, int slotIndex, String petName, PetType petType) {
        if (slotIndex < 0 || slotIndex >= saveSlots.size()) {
            System.out.println("Error: Invalid save slot index.");
            return;
        }
        if (!this.isAllowedToPlay()) {
            System.err.println("You are not currently allowed to play");
            return;
        }   
        SaveSlot newSlot = new SaveSlot(petType, petName);
        saveSlots.set(slotIndex, newSlot);
        activeSlotIndex = slotIndex;
        player.setActiveSlot(newSlot);
        player.startNewSession(); // Start tracking playtime
        isRunning = true;
        System.out.println("Started new game in slot " + slotIndex + " with pet " + petName + " (" + petType + ")");
    }

    /**
     * Allows you to load the game
     * @param slotIndex The save index of the save slot they would like to load
     */
    public void loadGame(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= saveSlots.size()) {
            System.out.println("Error: Invalid save slot index.");
            return;
        }

        SaveSlot slotToLoad = saveSlots.get(slotIndex);

        if (slotToLoad == null) {
            String fileName = "save" + (slotIndex + 1) + ".json";
            slotToLoad = new SaveSlot(fileName);                  
            saveSlots.set(slotIndex, slotToLoad);
        }

        if (slotToLoad.getPet() == null) {
            System.out.println("Error: Failed to load save file or it's empty.");
            return;
        }

        if (!this.isAllowedToPlay()) {
            System.err.println("You are not currently allowed to play");
            return;
        }

        activeSlotIndex = slotIndex;
        player.setActiveSlot(slotToLoad);                         
        player.startNewSession(); // tracking playtime
        isRunning = true;

        System.out.println("Game loaded from slot " + (slotIndex + 1) + ". Active pet: " + slotToLoad.getPet().getName());
    }

    /**
     * Saves a save slot
     *
     * @param slot the save slot we want to save to
     */
    public void saveGame() {
        String fileName = "save_slot_".concat(String.valueOf(this.activeSlotIndex)).concat(".json");
        this.saveSlots.get(activeSlotIndex).saveToFile(fileName);
    }

    /**
     * Exits the game
     */
    public void exitGame() {
        System.out.println("Exiting game...");
        if (this.player.getActiveSlot() != null) {
            this.saveGame();
            this.player.endCurrentSession();
        }
        this.isRunning = false;
        System.out.println("Game exited.");
    }

    /**
     * Checks if the player is allowed to play
     *
     * @return true if allowed to play, false otherwise
     */
    public boolean isAllowedToPlay() {
        if (this.parent == null) {
            return true;
        }
        LocalTime now = LocalTime.now();
        if (!now.isBefore(this.parent.getStartTime()) && !now.isAfter(this.parent.getEndTime())) {
            return true;
        } else {
            System.out.println("You are not allowed to play at this time.");
            return false;
        }
    }

    /**
     * Runs the feedPet command
     * @param itemName the name of the item we feed the pet
     */
    public void feedPet(String itemName) {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) {
            return;
        }
        Pet pet = currentSlot.getPet();

        if (pet.getCurrentState() == PetState.DEAD || pet.getCurrentState() == PetState.SLEEPING) {
            System.out.println("Pet is not in a state to be fed.");
            return;
        }
        if (pet.getCurrentState() == PetState.ANGRY) {
            System.out.println("Pet is too angry to eat!");
            return;
        }

        Item itemToUse = currentSlot.getInventory().findItemByName(itemName);

        if (itemToUse instanceof FoodItem) {
            FoodItem foodItem = (FoodItem) itemToUse;
            if (foodItem.getQuantity() > 0) {
                pet.feed(foodItem);
                FoodItem itemToRemove = new FoodItem(foodItem.getName(), foodItem.getDescription(), foodItem.getPrice(), 1, foodItem.getFullnessBoost());
                currentSlot.getInventory().removeItem(itemToRemove);
                currentSlot.setScore(currentSlot.getScore() + 5);
                System.out.println("Fed " + pet.getName() + " with " + itemName + ". Score +5.");
            } else {
                System.out.println("You don't have any " + itemName + " left.");
            }
        } else if (itemToUse != null) {
            System.out.println(itemName + " is not food!");
        } else {
            System.out.println("You don't have an item called " + itemName + ".");
        }
    }

    /**
     * Gives a giftitem to the pet
     * @param itemName the giftitem we want to give to the pet
     */
    public void giveGiftToPet(String itemName) {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) return;
        Pet pet = currentSlot.getPet();

        // Check pet state validity (Can give gifts when angry)
        if (pet.getCurrentState() == PetState.DEAD || pet.getCurrentState() == PetState.SLEEPING) {
            System.out.println(pet.getName() + " cannot receive gifts while " + pet.getCurrentState());
            return;
        }

        Item itemToUse = currentSlot.getInventory().findItemByName(itemName);

        if (itemToUse instanceof GiftItem) {
            GiftItem giftItem = (GiftItem) itemToUse;
            if (giftItem.getQuantity() > 0) {
                pet.giveGift(giftItem);
                GiftItem itemToRemove = new GiftItem(giftItem.getName(), giftItem.getDescription(), giftItem.getPrice(), 1, giftItem.getHappinessBoost());
                currentSlot.getInventory().removeItem(itemToRemove);
                currentSlot.setScore(currentSlot.getScore() + 10);
                System.out.println("Gave " + pet.getName() + " a " + itemName + ". Score +10.");
            } else {
                System.out.println("You don't have any " + itemName + " left.");
            }
        } else if (itemToUse != null) {
            System.out.println(itemName + " is not a gift!");
        } else {
            System.out.println("You don't have an item called " + itemName + ".");
        }
    }

    /**
     * THe command to play with the pet
     */
    public void playWithPet() {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) return;
        Pet pet = currentSlot.getPet();

        if (pet.getCurrentState() == PetState.DEAD || pet.getCurrentState() == PetState.SLEEPING) {
            System.out.println(pet.getName() + " cannot play while " + pet.getCurrentState());
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        if (pet.getLastPlayedWith() != null && Duration.between(pet.getLastPlayedWith(), now).compareTo(PLAY_COOLDOWN) < 0) {
            Duration remaining = PLAY_COOLDOWN.minus(Duration.between(pet.getLastPlayedWith(), now));
            System.out.println(pet.getName() + " is tired from playing. Cooldown remaining: " + remaining.toMinutes() + " minutes.");
            return;
        }

        pet.play();
        currentSlot.setScore(currentSlot.getScore() + 15);
        System.out.println("Played with " + pet.getName() + ". Score +15.");
    }

    /**
     * The command to put the pet to bed
     */
    public void putPetToBed() {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) return;
        Pet pet = currentSlot.getPet();

        if (pet.getCurrentState() == PetState.DEAD) {
            System.out.println(pet.getName() + " cannot sleep while " + pet.getCurrentState());
            return;
        }
        if (pet.getCurrentState() == PetState.SLEEPING) {
            System.out.println(pet.getName() + " is already sleeping.");
            return;
        }

        pet.goToBed();
        currentSlot.setScore(currentSlot.getScore() + 2);
        System.out.println("Put " + pet.getName() + " to bed. Score +2.");
    }


    /**
     * The command to exercise the pet
     */
    public void exercisePet() {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) return;
        Pet pet = currentSlot.getPet();

        if (pet.getCurrentState() == PetState.DEAD || pet.getCurrentState() == PetState.SLEEPING) {
            System.out.println(pet.getName() + " cannot exercise while " + pet.getCurrentState());
            return;
        }
        if (pet.getCurrentState() == PetState.ANGRY) {
            System.out.println(pet.getName() + " is too angry to exercise!");
            return;
        }

        pet.exercise();
        currentSlot.setScore(currentSlot.getScore() + 444);
        System.out.println("Exercised " + pet.getName() + ". Score +444.");
    }

    /**
     * The command to take the pet to the vet
     */
    public void takePetToVet() {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) return;
        Pet pet = currentSlot.getPet();

        if (pet.getCurrentState() == PetState.DEAD) {
            System.out.println(pet.getName() + " cannot go to the vet while " + pet.getCurrentState());
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        if (pet.getLastTakenToVet() != null && Duration.between(pet.getLastTakenToVet(), now).compareTo(VET_COOLDOWN) < 0) {
            Duration remaining = VET_COOLDOWN.minus(Duration.between(pet.getLastTakenToVet(), now));
            System.out.println(pet.getName() + " is still recovering from the last vet visit. Cooldown remaining: " + remaining.toHours() + " hours.");
            return;
        }
    }

    /**
     * The command to collect the pet's poop
     */
    public void collectPoop() {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) return;
        Pet pet = currentSlot.getPet();

        if (pet.getCurrentState() == PetState.DEAD || pet.getCurrentState() == PetState.SLEEPING) {
            System.out.println(pet.getName() + " cannot poop while " + pet.getCurrentState());
            return;
        }
        
        if (pet.hasPooped()) {
            int coinsEarned = 1;
            currentSlot.setCoins(currentSlot.getCoins() + coinsEarned);
            pet.setPooped(false);
            currentSlot.setScore(currentSlot.getScore() + 1);
            System.out.println("Collected poop from " + pet.getName() + ". Score +1. Coins +1.");
        } else {
            System.out.println(pet.getName() + " has not pooped yet.");
        }
    }

    /**
     * The command to display the shop
     */
    public void displayShop() {
        System.out.println("\n--- Shop ---");
        if (shop.getAvailableItems().isEmpty()) {
            System.out.println("Shop is currently empty.");
        } else {
            for (Item item : shop.getAvailableItems()) {
                System.out.println("- " + item.getName() + " (" + item.getDescription() + ") - Price: " + item.getPrice() + " coins");
            }
        }
        System.out.println("------------");
    }

    /**
     * The function to buy from the shop
     * @param item The item the player wants
     * @param slot the saveslot we are currently in
     */
    public void buyFromShop(Item item, SaveSlot slot) {
        SaveSlot currentSlot = this.player.getActiveSlot();
        if (currentSlot == null) return;
        shop.purchaseItem(item, currentSlot);
    }


    /**
     * Th function to revive a pet
     * @param slotIndex the save slot inde we want to use to revive the pet
     * @param password the hardcoded password
     */
    public void parentRevivePet(int slotIndex, String password) {
        if (this.parent == null) {
            return;
        }
        if (this.parent.checkPassword(password)) {
            SaveSlot slotToRevive = this.saveSlots.get(slotIndex);
            if (slotToRevive == null) {
                System.out.println("Error: No save data found in slot " + slotIndex);
                return;
            }
            Pet pet = slotToRevive.getPet();
            if (pet.getCurrentState() == PetState.DEAD) {
                pet.revive();
                System.out.println("Pet " + pet.getName() + " has been revived by the parent.");
            } else {
                System.out.println("Pet is not dead, no need to revive.");
            }
        } else {
            System.out.println("Incorrect password. Pet cannot be revived.");
        }
    }

    /**
     * Gets save slots
     * @return the save slots
     */
    public List<SaveSlot> getSaveSlots() {
        return saveSlots;
    }

    /**
     * Gets the player
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Gets the shop
     * @return the shop
     */
    public Shop getShop() {
        return shop;
    }

    /**
     * Checks if running
     * @return true if running false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }

    public static Game getInstance() {
        if (instance == null) {
            instance = new Game();
        }
        return instance;
    }

    
    public static void resetInstance() {
        instance = new Game();
    }
    
    public Parent getParent() {
    	return parent;
    }

}
