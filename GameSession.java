import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Tracks the time elapsed in the current game session.
 * @author Ryan Hunter
 */
public class GameSession{
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    /**
     * The constructor for GameSession.
     * @param startTime the time at which we start.
     */
    public GameSession(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    /**
     * Gets the start time for the session.
     * @return the start time.
     */
    public LocalDateTime getStartTime() {
        return this.startTime;
    }

    /**
     * Gets the endtime for the session.
     * @return the endtime.
     */
    public LocalDateTime getEndTime() {
        return this.endTime;
    }

    /**
     * Sets the endtime for the session.
     * @param endTime the endtime. 
     */
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    /**
     * Gets the duration of the session.
     * @return The duration of the session.
     */
    public Duration calculateDuration() {
        // If session finished
        if (this.startTime != null && this.endTime != null) {
            return Duration.between(this.startTime, this.endTime);
        }
        // If session ongoing
        if (this.startTime != null && this.endTime == null) {
            return Duration.between(this.startTime, LocalDateTime.now());
        }
        // If session never started
        return Duration.ZERO;
    }
} 

