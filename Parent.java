import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

/**
 * The parent class, defines the parent
 * @author Ryan Hunter, Abdullahi Ahmed
 */
public class Parent{

    private final String HARD_CODED_PASSWORD = "parent";
    private final String password;
    private LocalTime allowedStartTime;
    private LocalTime allowedEndTime;
    private boolean timeRestrictionEnabled;

    /**
     * Constructor for Parent class
     */
    public Parent(String password) {
        this.password = password;
        this.timeRestrictionEnabled = false;

        this.allowedStartTime = LocalTime.MIN;
        this.allowedEndTime = LocalTime.MAX;
        System.out.println("Parent: Controls initialized. Restriction initially DISABLED.");
    }

    public LocalTime getEndTime() {
        return allowedEndTime;
    }

    public LocalTime getStartTime() {
        return allowedStartTime;
    }

    /**
     * Sets the times when the player is allowed
     * @param startAllowed the start of their allowed time to play
     * @param endAllowed the end of their allowed time to play
     */
    public void setAllowedTimes(LocalTime startAllowed, LocalTime endAllowed) {
        this.allowedStartTime = startAllowed != null ? startAllowed : LocalTime.MIN;
        this.allowedEndTime = endAllowed != null ? endAllowed : LocalTime.MAX;
        System.out.println("Parent Control: Allowed play time set to " + allowedStartTime + " - " + allowedEndTime);
    }

    /**
     * Revives a pet
     * @param pet the pet to be revived 
     */
    public void revivePet(Pet pet) {
        if (pet != null) {
            System.out.println("Parent Control: Attempting to revive pet '" + pet.getName() + "'...");
            pet.revive();
        } else {
            System.out.println("Parent Control Error: No pet provided to revive.");
        }
    }

    /**
     * Resets the playtime stats
     */
    public void resetPlaytimeStats(Player player) {
        if (player != null) {
            System.out.println("Parent Control: Resetting playtime stats for Player.");
            player.clearGameSessions();
        }
        else {
            System.out.println("Parent Control Error: No player provided to reset stats.");
        }
    }

    /**
     * Gets the total playtime
     */
    public Duration getTotalPlaytime(Player player) {
        if (player != null) {
            return player.getTotalPlaytime();
        }
        System.out.println("Parent Control Error: No player provided to get playtime.");
        return Duration.ZERO;
    }

    /**
     * Gets the average playtime
     */
    public Duration getAveragePlaytime(Player player) {
    
        if (player != null) {
            List<GameSession> sessions = player.getGameSessions();
            if (sessions.isEmpty()) {
                return Duration.ZERO;
            }
            Duration total = player.getTotalPlaytime();
            return total.dividedBy(sessions.size());
        }
        System.out.println("Parent Control Error: No player provided to get average playtime.");
        return Duration.ZERO;
    }

    /**
     * checks the password that they imput against the hardcoded password
     * @param password their password input
     * @return true if they get the right password, false otherwise
     */
   public boolean checkPassword(String password) {
    	return HARD_CODED_PASSWORD.equals(password);
    }


    /**
     * Enables the time restriction
     */
    public void enableTimeRestriction() {
        timeRestrictionEnabled = true;
    }

    /**
     * Disables the time restriction
     */
    public void disableTimeRestriction() {
        timeRestrictionEnabled = false;
    }    
}