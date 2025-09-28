import java.time.Duration;
import java.time.LocalDateTime;

/**
 * The pet class, defines the pet's current state and the impact of commands
 * 
 * @author Ryan Hunter, Abdullahi Ahmed
 */
public class Pet {

    // Current level of stats
    private int health;
    private int sleepiness;
    private int fullness;
    private int happiness;
    // Defining maximums for stats
    private int maxHealth;
    private int maxSleepiness;
    private int maxFullness;
    private int maxHappiness;
    // Defining pet's state, type, sprite and name
    private PetState currentState;
    private PetType petType;
    private Sprite sprite;
    private String name;
    // Defining lastPlayedWith and lastTakenToVets
    private transient LocalDateTime lastPlayedWith;
    private transient LocalDateTime lastTakenToVet;


    private boolean hasPooped = false;

    private static double BASE_FULLNESS_DECAY = 0.1;
    private static double BASE_HAPPINESS_DECAY = 0.1;
    private static double BASE_SLEEPINESS_DECAY = 0.1;
    private static double SLEEP_RECOVERY_RATE = 3;
    private static double HEALTH_DECAY_HUNGER = 0.1;
    private static double HEALTH_DECAY_TIRED = 0.1;

    /**
     * Constructor for the Pet class
     * 
     * @param petType the type of pet
     * @param name    the name of the pet
     */
    public Pet(PetType petType, String name) {
        this.name = name;
        this.petType = petType;

        this.maxHealth = 100;
        this.maxSleepiness = 100;
        this.maxFullness = 100;
        this.maxHappiness = 100;

        this.health = this.maxHealth;
        this.sleepiness = this.maxSleepiness;
        this.fullness = this.maxFullness;
        this.happiness = this.maxHappiness;

        this.currentState = PetState.NORMAL;
        this.sprite = new Sprite();
        this.sprite.setState(this.currentState);

        this.hasPooped = false;

        LocalDateTime now = LocalDateTime.now();
        this.lastPlayedWith = now;
        this.lastTakenToVet = now;

        System.out.println(
                "Pet: Created '" + this.name + "' (" + this.petType + "). Initial State: " + this.currentState);
    }

    /**
     * Gets the name.
     * @return the name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the pet type.
     * @return the pet type.
     */
    public PetType getPetType() {
        return petType;
    }

    /**
     * Gets the pet health.
     * @return the pet health.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Gets the pet's sleepiness.
     * @return the pet's sleepiness.
     */
    public int getSleepiness() {
        return sleepiness;
    }

    /**
     * Gets the pet's fullness.
     * @return the pet's fullness.
     */
    public int getFullness() {
        return fullness;
    }

    /**
     * Gets the pet's happiness.
     * @return the pet's happiness.
     */
    public int getHappiness() {
        return happiness;
    }


    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(health, this.maxHealth));
    }

    public void setSleepiness(int sleepiness) {
        this.sleepiness = Math.max(0, Math.min(sleepiness, this.maxSleepiness));
    }

    public void setFullness(int fullness) {
        this.fullness = Math.max(0, Math.min(fullness, this.maxFullness));
    }

    public void setHappiness(int happiness) {
        this.happiness = Math.max(0, Math.min(happiness, this.maxHappiness));
    }

    /**
     * Gets the pet's current state.
     * @return the current state.
     */
    public PetState getCurrentState() {
        return currentState;
    }

    /**
     * Gets the pet's sprite.
     * @return the pet's sprite.
     */
    public Sprite getSprite() {
        return sprite;
    }

    /**
     * Gets the max health of the pet.
     * @return the maximum health.
     */
    public int getMaxHealth() {
        return maxHealth;
    }

    /**
     * Gets the max sleepiness.
     * @return the max sleepiness.
     */
    public int getMaxSleepiness() {
        return maxSleepiness;
    }

    /**
     * gets the max fullness
     * @return the max fullness
     */
    public int getMaxFullness() {
        return maxFullness;
    }

    /**
     * gets the max happiness
     * @return the max happiness
     */
    public int getMaxHappiness() {
        return maxHappiness;
    }

    /**
     * Gets when the pet was last played with.
     * @return the time the pet was last played with.
     */
    public LocalDateTime getLastPlayedWith() {
        return lastPlayedWith;
    }

    /**
     * Gets the time when the pet was last taken to vet.
     * @return the time pet was last taken to vet.
     */
    public LocalDateTime getLastTakenToVet() {
        return lastTakenToVet;
    }

    /**
     * Updates the pet's state based on its current vital statistics.
     * Calls sprite.setState() if the state changes.
     */
    private void updateInternalState() {
        PetState previousState = this.currentState;
        
        if (this.health <= 0) {
            this.currentState = PetState.DEAD;
        }
        else if (this.sleepiness == 0) { 
            this.currentState = PetState.SLEEPING;
        }
        else if (this.fullness == 0) {
            this.currentState = PetState.HUNGRY;
        }
        else if (this.happiness == 0) { 
            this.currentState = PetState.ANGRY;
        }
        else {
            if (this.currentState == PetState.SLEEPING) {
            // Remain sleeping until fully awake
                if (this.sleepiness >= this.maxSleepiness) {
                    this.currentState = PetState.NORMAL;
                }
            } 
            else {
                this.currentState = PetState.NORMAL;
            }
        }

        if (previousState != this.currentState) {
            this.sprite.setState(this.currentState);
            System.out.println("Pet: " + this.name + " changed state from " + previousState + " to " + this.currentState);
        }
    }

    /**
     * Gives a FoodItem to a pet, increasing its fullness
     * 
     * @param item the FoodItem
     */
    public void feed(FoodItem item) {
        if (this.currentState == PetState.DEAD) {
            System.out.println("Pet '" + name + "': Cannot eat while " + this.currentState + ".");
            return;
        }
        
        this.fullness = Math.min(this.maxFullness, this.fullness + item.getFullnessBoost());
        // If also increases happiness...

        this.happiness = Math.min(this.maxHappiness, this.happiness + item.getFullnessBoost());
        updateInternalState();
        System.out.println("Pet '" + name + "': Ate " + item.getName() + ". Fullness: " + this.fullness + ", Happiness: " + this.happiness);
        
    }

    /**
     * Gives a GiftItem to a pet, increasing its happiness
     * 
     * @param item the GidtItem
     */
    public void giveGift(GiftItem item) {
        if (this.currentState == PetState.DEAD || this.currentState == PetState.SLEEPING) {
            System.out.println("Pet '" + name + "': Cannot receive gifts while " + this.currentState + ".");
            return;
        }
        
        this.happiness = Math.min(this.maxHappiness, this.happiness + item.getHappinessBoost());
        updateInternalState();
        System.out.println("Pet '" + name + "': Received " + item.getName() + ". Happiness: " + this.happiness);
    }

    /**
     * Makes a pet sleep
     */
    public void goToBed() {
        if (this.currentState != PetState.DEAD) {
            this.currentState = PetState.SLEEPING;
            this.sprite.setState(this.currentState);
            System.out.println("Pet '" + name + "': Went to bed.");
        }
        else {
            System.out.println("Pet '" + name + "': Cannot sleep while " + this.currentState + ".");
        }
    }

    /**
     * Gives a pet health as long as there is no cooldown
     */
    public void takeToVet() {
        if (this.currentState != PetState.DEAD) {
            this.health = this.maxHealth; // Vet restores full health
            // Maybe vet visit costs coins? (Handled in Game logic)
            this.lastTakenToVet = LocalDateTime.now();
            System.out.println("Pet '" + name + "': Visited the vet. Health fully restored!");
            updateInternalState();
        } else {
            System.out.println("Pet '" + name + "': Cannot take to vet while DEAD.");
        }
    }

    /**
     * Increases pet's happiness as long as there is no cooldown
     */
    public void play() {
        if (this.currentState == PetState.DEAD || this.currentState == PetState.SLEEPING) {
            System.out.println("Pet '" + name + "': Cannot play while " + this.currentState + ".");
            return;
        }

        this.happiness = Math.min(this.maxHappiness, this.happiness + 20);
        this.fullness = Math.max(0, this.fullness - 10);
        this.sleepiness = Math.min(this.maxSleepiness, this.maxSleepiness - 15);
        this.lastPlayedWith = LocalDateTime.now();
        System.out.println("Pet '" + name + "': Played! Stats: Hap:" + happiness + " Full:" + fullness + " Sleep:" + sleepiness);
        updateInternalState();
    }

    /**
     * Lowers sleep and hunger values but increases pet health
     */
    public void exercise() {
        if (this.currentState == PetState.DEAD || this.currentState == PetState.SLEEPING) {
            System.out.println("Pet '" + name + "': Cannot play while " + this.currentState + ".");
            return;
        }

        this.health = Math.min(this.maxHealth, this.health + 5);
        this.fullness = Math.max(0, this.fullness - 20);
        this.sleepiness = Math.min(this.maxSleepiness, this.maxSleepiness - 25);
        System.out.println("Pet '" + name + "': Exercised. Stats: Health:" + health + " Full:" + fullness + " Sleep:" + sleepiness);
        updateInternalState();
    }

    public void revive() {
        if (this.currentState == PetState.DEAD) {
            this.health = this.maxHealth;
            this.sleepiness = this.maxSleepiness;
            this.fullness = this.maxFullness;
            this.happiness = this.maxHappiness;
            this.currentState = PetState.NORMAL;
            this.sprite.setState(this.currentState);
            this.hasPooped = false;
            System.out.println("Pet '" + this.name + "': Has been revived!");
        } else{
            System.out.println("Pet '" + this.name + "' is not dead and cannot be revived.");
        }
    }

    /**
     * Sets the poop to true    
     */
    public void tryPoop() {
        this.hasPooped = true;
        System.out.println("Debug: " + this.name + " set hasPooped=true");
    }

    /**
     * Gets hasPooped
     * @return hasPooped
     */
    public boolean hasPooped() {
        return this.hasPooped;
    }

    /**
     * Sets hasPooped
     * @param pooped whether or not the pet pooped
     */
    public void setPooped(boolean pooped) {
        this.hasPooped = pooped;
    }



    /**
     * Updates the pet's stats
     * @param timePassed the amount of time passed since last update
     */
    public void updateStats(Duration timePassed) {
        if (this.currentState == PetState.DEAD) {
            return; // No updates for a dead pet
        }

        long secondsPassed = timePassed.getSeconds();
        if (secondsPassed <= 0) {
            return; // No significant time passed
        }

        // --- Apply Stat Changes Based on Current State ---
        if (this.currentState == PetState.SLEEPING) {
            // Recover sleepiness while sleeping
            this.sleepiness = Math.min(this.maxSleepiness, this.sleepiness + (int) (secondsPassed * SLEEP_RECOVERY_RATE));
            // Still get hungry while sleeping (maybe slower?)
            this.fullness = Math.max(0, this.fullness - (int) (secondsPassed * BASE_FULLNESS_DECAY * 0.5)); // Example: half rate
            // Happiness might decay slower or not at all while sleeping
            this.happiness = Math.max(0, this.happiness - (int) (secondsPassed * BASE_HAPPINESS_DECAY * 0.2)); // Example: very slow rate

        } else {
            // Normal decay when awake
            this.fullness = Math.max(0, this.fullness - (int) (secondsPassed * BASE_FULLNESS_DECAY));
            this.happiness = Math.max(0, this.happiness - (int) (secondsPassed * BASE_HAPPINESS_DECAY));
            this.sleepiness = Math.max(0, this.sleepiness - (int) (secondsPassed * BASE_SLEEPINESS_DECAY)); // Get sleepier

            // Health decay due to extreme conditions (only when awake)
            if (this.fullness == 0) {
                this.health = Math.max(0, this.health - (int) (secondsPassed * HEALTH_DECAY_HUNGER));
                System.out.println("Warning: " + name + " is starving! Health decreasing.");
            }
            if (this.sleepiness == 0) { // If fully sleepy but not in SLEEPING state
                this.health = Math.max(0, this.health - (int) (secondsPassed * HEALTH_DECAY_TIRED));
                System.out.println("Warning: " + name + " is exhausted! Health decreasing.");
            }
        }

        // Ensure stats don't exceed bounds (though most logic uses Math.min/max)
        this.health = Math.min(this.maxHealth, Math.max(0, this.health));
        this.sleepiness = Math.min(this.maxSleepiness, Math.max(0, this.sleepiness));
        this.fullness = Math.min(this.maxFullness, Math.max(0, this.fullness));
        this.happiness = Math.min(this.maxHappiness, Math.max(0, this.happiness));

        // Update the internal state based on the new stats
        updateInternalState();
    }

    public void setState(PetState current) {
    	this.sprite.setState(current);
    	this.currentState = current;
    	updateInternalState() ;
    }

}