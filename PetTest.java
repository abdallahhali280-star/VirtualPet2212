import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {
    Pet testPet = new Pet(PetType.HAMSTER, "Fendi");
    FoodItem testFood = new FoodItem("Soup", "Bad, unchunky-soup", 12, 2, 5);
    GiftItem testGift = new GiftItem("Cardboard box", "For the discerning stealth archer", 25, 1, 150);

    @Test
    void feed() {
        testPet.setFullness(50);
        testPet.feed(testFood);
        assertEquals(55, testPet.getFullness());

    }

    @Test
    void giveGift() {
        testPet.setHappiness(50);
        testPet.giveGift(testGift);
        assertEquals(100, testPet.getHappiness());
    }

    @Test
    void takeToVet() {
        testPet.setHealth(50);
        testPet.takeToVet();
        assertEquals(100, testPet.getHealth());
    }

    @Test
    void play() {
        testPet.setHappiness(50);
        testPet.setSleepiness(100);
        testPet.setFullness(100);
        testPet.play();
        assertEquals(70, testPet.getHappiness());
        assertEquals(90, testPet.getFullness());
        assertEquals(85, testPet.getSleepiness());
    }

    @Test
    void exercise() {
        testPet.setHealth(50);
        testPet.setSleepiness(100);
        testPet.setFullness(100);
        testPet.exercise();
        assertEquals(55, testPet.getHealth());
        assertEquals(80, testPet.getFullness());
        assertEquals(75, testPet.getSleepiness());


    }

    @Test
    void revive() {
        testPet.setHealth(0);
        testPet.updateStats(Duration.ofSeconds(2));
        testPet.revive();
        assertEquals(PetState.NORMAL, testPet.getCurrentState());
    }
}