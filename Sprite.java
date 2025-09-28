import java.util.HashMap;
import java.util.Map;
/**
 * The class that manages our sprites
 * @author Ryan Hunter
 */
public class Sprite {
    private Map<PetState, Image> stateImages;
    private Image currentImage; // Cached image

    /**
     * Our constructor, has the pet's current sprite based on ther state.
     */
    public Sprite() {
        this.stateImages = new HashMap<>();
        addStateImage(PetState.NORMAL, new Image("pet_normal.png"));
        addStateImage(PetState.SLEEPING, new Image("pet_sleeping.png"));
        addStateImage(PetState.ANGRY, new Image("pet_angry.png"));
        addStateImage(PetState.HUNGRY, new Image("pet_hungry.png"));
        addStateImage(PetState.DEAD, new Image("pet_dead.png"));
    }

    /**
     * Adds an image for the state of the pet.
     * @param state the pet state.
     * @param image the current image.
     */
    public void addStateImage(PetState state, Image image) {
        this.stateImages.put(state, image);
    }
    
    /**
     * Sets the state of the pet.
     * @param state the pet's state.
     */
    public void setState(PetState state) {
        Image newImage = this.stateImages.get(state);
        if (newImage != null) {
            if (this.currentImage != newImage) {
                this.currentImage = newImage;
                //this.currentImage.show();
                System.out.println("Sprite: State changed to " + state + ". Displaying image: " + currentImage);
            } 
        } else {
            System.out.println("Sprite Warning: No image found for state " + state + ". Using default/previous.");
            if (this.currentImage != newImage) {
                this.currentImage = this.stateImages.get(PetState.NORMAL); 
                System.out.println("Sprite: Falling back to NORMAL image: " + currentImage);
            }
        }
    }

    /**
     * Getter for current image.
     * @return The current image.
     */
    public Image getCurrentImage() {
        return this.currentImage;
    }

}