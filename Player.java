import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The play class, defines the player 
 * @author Ryan Hunter, Abdullahi Ahmed
 */
public class Player{

    private SaveSlot activeSlot;
    private List<GameSession> gameSessions;
    private GameSession currentSession;

    /**
     * Constructor for player
     */
    public Player() {
        this.gameSessions = new ArrayList<>();
        this.activeSlot = null;
        this.currentSession = null;
    }

    /**
     * Starts a new session
     */
    public void startNewSession() {
        this.endCurrentSession();

        this.currentSession = new GameSession(LocalDateTime.now());
        this.gameSessions.add(this.currentSession);
        System.out.println("Player: New game session started at " + this.currentSession.getStartTime());        
    }
    
    /**
     * Ends the current session
     */
    public void endCurrentSession() {
        if (this.currentSession != null && this.currentSession.getEndTime()  == null) {
            this.currentSession.setEndTime(LocalDateTime.now());
            System.out.println("Player: Game session ended at " + this.currentSession.getEndTime() +
                    ". Duration: " + this.currentSession.calculateDuration().toMinutes() + " minutes.");
        }
        this.currentSession = null;
    }

    /**
     * Gets the total play time of the player
     * @return their total play time
     */
    public Duration getTotalPlaytime() {
        Duration totalDuration = Duration.ZERO;
        for (GameSession session : gameSessions) {
            totalDuration = totalDuration.plus(session.calculateDuration());
        }
        return totalDuration;
    }

    /**
     * Getter for a gameSession
     * @return the game Session
     */
    public List<GameSession> getGameSessions() {
        return gameSessions;
    }


    /**
     * Getter for activeSlot
     * @return the activeSlot
     */
    public SaveSlot getActiveSlot() {
        return this.activeSlot;
    }

    /**
     * Setter for activeSlot
     */
    public void setActiveSlot(SaveSlot slot) {
        this.activeSlot = slot;
    }
    
    public void clearGameSessions() {
        this.gameSessions = new ArrayList<>();
        this.activeSlot = null;
        this.currentSession = null;
    }

}