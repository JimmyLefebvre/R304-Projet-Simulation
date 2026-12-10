package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Food;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.humanoids.Elf;

/**
 * Vérifie les effets propres aux bâtiments sur leurs occupants et leur état.
 */
class BuildingBehaviourTest {

    private final Elf elf = new Elf("Jingle", Character.Gender.MALE, 120);
    private final Reindeer reindeer = new Reindeer("Rudolph", Character.Gender.MALE, 10);

    @Test
    void dormitoryPutsOccupantsToSleepAndWakesThem() throws Exception {
        Dormitory dorm = new Dormitory();
        dorm.welcome(elf);
        assertTrue(elf.isResting());
        dorm.removeCharacter(elf);
        assertFalse(elf.isResting());
        assertNull(dorm.getOccupantsGender());
    }

    @Test
    void dormitoryKeepsItsGenderWhileSomeoneIsInside() throws Exception {
        Dormitory dorm = new Dormitory();
        Elf second = new Elf("Tom", Character.Gender.MALE, 50);
        dorm.welcome(elf);
        dorm.welcome(second);
        dorm.removeCharacter(elf);
        assertEquals(Character.Gender.MALE, dorm.getOccupantsGender());
    }

    @Test
    void dormitoryTickRestoresTiredness() throws Exception {
        Dormitory dorm = new Dormitory();
        elf.setTirednessStatus(50);
        dorm.welcome(elf);
        dorm.tick();
        assertEquals(51, elf.getTirednessStatus());
    }

    @Test
    void enclosureFreesItsTypeWhenTheLastCreatureLeaves() throws Exception {
        Enclosure pen = new Enclosure();
        pen.welcome(reindeer);
        assertTrue(reindeer.isResting());
        pen.removeCharacter(reindeer);
        assertFalse(reindeer.isResting());
        assertNull(pen.getCreatureType());
    }

    @Test
    void movingBetweenRestingBuildingsKeepsTheCharacterResting() throws Exception {
        Dormitory a = new Dormitory();
        Dormitory b = new Dormitory();
        elf.moveTo(a);
        elf.moveTo(b);
        assertTrue(elf.isResting());
        assertEquals(0, a.getNbPresentCharacters());
    }

    @Test
    void confectioneryFeedsAHungryCharacter() throws Exception {
        Warehouse supply = new Warehouse();
        supply.addFood(Food.COOKIE, 5);
        Confectionery shop = new Confectionery(supply);
        reindeer.setHungerStatus(50);
        shop.welcome(reindeer);
        shop.tick();
        assertEquals(70, reindeer.getHungerStatus());
        assertEquals(4, supply.getQuantity(Food.COOKIE));
    }

    @Test
    void confectioneryDoesNotFeedARestingCharacter() throws Exception {
        Warehouse supply = new Warehouse();
        supply.addFood(Food.COOKIE, 5);
        Confectionery shop = new Confectionery(supply);
        reindeer.setHungerStatus(50);
        reindeer.rest();
        shop.welcome(reindeer);
        shop.tick();
        assertEquals(50, reindeer.getHungerStatus());
        assertEquals(5, supply.getQuantity(Food.COOKIE));
    }

    @Test
    void confectioneryKeepsItsFoodWhenNobodyIsHungry() throws Exception {
        Warehouse supply = new Warehouse();
        supply.addFood(Food.COOKIE, 5);
        Confectionery shop = new Confectionery(supply);
        shop.welcome(reindeer);
        shop.tick();
        assertEquals(5, supply.getQuantity(Food.COOKIE));
    }

    @Test
    void confectioneryWithEmptyStockDoesNothing() throws Exception {
        Confectionery shop = new Confectionery(new Warehouse());
        reindeer.setHungerStatus(50);
        shop.welcome(reindeer);
        shop.tick();
        assertEquals(50, reindeer.getHungerStatus());
    }

    @Test
    void confectioneryNeedsASupply() {
        assertThrows(NullPointerException.class, () -> new Confectionery(null));
    }

    @Test
    void playgroundGetsDirtierEveryCleaningFrequencyTicks() {
        Playground p = new Playground();
        p.setCleaningFrequency(2);
        p.tick();
        assertEquals(Building.Cleanliness.GOOD, p.getCleanlinessLevel());
        p.tick();
        assertEquals(Building.Cleanliness.CORRECT, p.getCleanlinessLevel());
        p.tick();
        p.tick();
        assertEquals(Building.Cleanliness.BAD, p.getCleanlinessLevel());
    }
}