import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    private Player testPlayer = new Player();
    private Player unusedPlayer = new Player();

    @Test
    void getTotalPlaytime() {
        testPlayer.startNewSession();
        testPlayer.endCurrentSession();
        List<GameSession> testList = testPlayer.getGameSessions();
        for (GameSession testSession : testList){
            Duration expectedOutput = testSession.calculateDuration();
            Duration actualOutput = testPlayer.getTotalPlaytime();
            assertEquals(expectedOutput, actualOutput);
        }



    }

    @Test
    void clearGameSessions() {
        testPlayer.startNewSession();
        testPlayer.endCurrentSession();
        testPlayer.clearGameSessions();
        boolean actualOutput = (testPlayer.getGameSessions().equals(testPlayer.getGameSessions()));
        boolean expectedOutput = true;
        assertEquals(expectedOutput, actualOutput);
    }
}