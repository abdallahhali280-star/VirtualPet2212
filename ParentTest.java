import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class ParentTest {

    @Test
    void revivePet() {
        Pet testPet = new Pet(PetType.HAMSTER, "Fendi");
        Parent testParent = new Parent("parent");
        testPet.setHealth(0);
        testPet.updateStats(Duration.ofSeconds(2));
        testParent.revivePet(testPet);
        assertEquals(PetState.NORMAL, testPet.getCurrentState());
    }
}