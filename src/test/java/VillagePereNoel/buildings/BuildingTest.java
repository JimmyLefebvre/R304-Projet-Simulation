package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Elf;

class BuildingTest {

    private MagicSchool school;
    private Elf elf;

    @BeforeEach
    void setUp() {
        school = new MagicSchool();
        elf = new Elf("Jingle", Character.Gender.MALE, 120);
    }

    @Test
    void welcomeAddsCharacter() {
        assertTrue(school.welcome(elf));
        assertEquals(1, school.getNbPresentCharacters());
        assertTrue(school.getPresentCharacters().contains(elf));
    }

    @Test
    void welcomeRefusesWhenFull() {
        school.setWelcomingCapacity(1);
        assertTrue(school.welcome(elf));
        assertFalse(school.welcome(new Elf("Tinsel", Character.Gender.FEMALE, 90)));
        assertEquals(1, school.getNbPresentCharacters());
    }

    @Test
    void newBuildingIsClean() {
        assertEquals(Building.Cleanliness.good, school.getCleanlinessLevel());
    }

    @Test
    void cleanFixesEmptyDirtyBuilding() {
        school.setCleanlinessLevel(Building.Cleanliness.bad);
        school.clean();
        assertEquals(Building.Cleanliness.good, school.getCleanlinessLevel());
    }

    @Test
    void cleanIsRefusedWhenOccupied() {
        school.welcome(elf);
        school.setCleanlinessLevel(Building.Cleanliness.bad);
        school.clean();
        assertEquals(Building.Cleanliness.bad, school.getCleanlinessLevel());
    }

    @Test
    void cleanLeavesCorrectBuildingAlone() {
        school.setCleanlinessLevel(Building.Cleanliness.correct);
        school.clean();
        assertEquals(Building.Cleanliness.correct, school.getCleanlinessLevel());
    }

    @Test
    void schoolGivesMagicAndCostsEnergy() {
        school.welcome(elf);
        school.performActivities();
        assertEquals(Character.INITIAL_MAGIC + 1, elf.getXmasMagicStatus());
        assertEquals(99, elf.getTirednessStatus());
    }

    @Test
    void dormitoryRaisesTirednessInsteadOfLoweringIt() {
        Dormitory dorm = new Dormitory();
        dorm.setOccupantsGender(Character.Gender.MALE);
        elf.setTirednessStatus(50);
        dorm.welcome(elf);
        dorm.performActivities();
        assertEquals(Character.INITIAL_MAGIC + 1, elf.getXmasMagicStatus());
        assertEquals(51, elf.getTirednessStatus());
    }

    @Test
    void everyoneInsideIsAffected() {
        Elf other = new Elf("Tinsel", Character.Gender.FEMALE, 90);
        school.welcome(elf);
        school.welcome(other);
        school.performActivities();
        assertEquals(Character.INITIAL_MAGIC + 1, elf.getXmasMagicStatus());
        assertEquals(Character.INITIAL_MAGIC + 1, other.getXmasMagicStatus());
    }

    @Test
    void emptyBuildingDoesNothing() {
        assertDoesNotThrow(school::performActivities);
    }

    @Test
    void activitiesNeverExceedBounds() {
        elf.setXmasMagicStatus(100);
        elf.setTirednessStatus(0);
        school.welcome(elf);
        school.performActivities();
        assertEquals(Character.MAX_STAT, elf.getXmasMagicStatus());
        assertEquals(Character.MIN_STAT, elf.getTirednessStatus());
    }
}