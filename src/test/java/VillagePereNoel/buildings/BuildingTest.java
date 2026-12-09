package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.BuildingNotCleanableException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

class BuildingTest {

    static class Probe extends Building {
        int arrivals;
        int departures;
        int presences;

        Probe(int capacity) { super("Probe", 10, capacity); }

        @Override public boolean isAllowed(Character c) { return true; }
        @Override protected void onPresence(Character c) { presences++; }
        @Override protected void onArrival(Character c) { arrivals++; }
        @Override protected void onDeparture(Character c) { departures++; }
    }

    private MagicSchool school;
    private Elf elf;

    @BeforeEach
    void setUp() {
        school = new MagicSchool();
        elf = new Elf("Jingle", Character.Gender.MALE, 120);
    }

    @Test
    void welcomeAddsCharacter() throws Exception {
        school.welcome(elf);
        assertEquals(1, school.getNbPresentCharacters());
        assertTrue(school.getPresentCharacters().contains(elf));
    }

    @Test
    void welcomeRefusesWhenFull() throws Exception {
        school.setWelcomingCapacity(1);
        school.welcome(elf);
        Elf other = new Elf("Tinsel", Character.Gender.FEMALE, 90);
        assertThrows(BuildingFullException.class, () -> school.welcome(other));
        assertEquals(1, school.getNbPresentCharacters());
        assertTrue(school.isFull());
    }

    @Test
    void welcomeRefusesForbiddenCharacter() {
        assertThrows(ForbiddenCharacterException.class, () -> new Dormitory().welcome(elf));
    }

    @Test
    void forbiddenIsCheckedBeforeCapacity() {
        Dormitory dorm = new Dormitory();
        dorm.setWelcomingCapacity(0);
        assertThrows(ForbiddenCharacterException.class, () -> dorm.welcome(elf));
    }

    @Test
    void newBuildingIsClean() {
        assertEquals(Building.Cleanliness.GOOD, school.getCleanlinessLevel());
    }

    @Test
    void dirtyWorsensStepByStep() {
        school.dirty();
        assertEquals(Building.Cleanliness.CORRECT, school.getCleanlinessLevel());
        school.dirty();
        assertEquals(Building.Cleanliness.BAD, school.getCleanlinessLevel());
        school.dirty();
        assertEquals(Building.Cleanliness.BAD, school.getCleanlinessLevel());
    }

    @Test
    void cleanFixesEmptyDirtyBuilding() throws Exception {
        school.setCleanlinessLevel(Building.Cleanliness.BAD);
        school.clean();
        assertEquals(Building.Cleanliness.GOOD, school.getCleanlinessLevel());
    }

    @Test
    void cleanIsRefusedWhenOccupied() throws Exception {
        school.welcome(elf);
        school.setCleanlinessLevel(Building.Cleanliness.BAD);
        assertThrows(BuildingNotCleanableException.class, school::clean);
        assertEquals(Building.Cleanliness.BAD, school.getCleanlinessLevel());
    }

    @Test
    void cleanIsRefusedWhenNotDirty() {
        assertThrows(BuildingNotCleanableException.class, school::clean);
        school.setCleanlinessLevel(Building.Cleanliness.CORRECT);
        assertThrows(BuildingNotCleanableException.class, school::clean);
        assertEquals(Building.Cleanliness.CORRECT, school.getCleanlinessLevel());
    }

    @Test
    void schoolGivesMagicAndCostsEnergy() throws Exception {
        school.welcome(elf);
        school.tick();
        assertEquals(Character.INITIAL_MAGIC + 1, elf.getXmasMagicStatus());
        assertEquals(99, elf.getTirednessStatus());
    }

    @Test
    void dormitoryRaisesTirednessInsteadOfLoweringIt() throws Exception {
        Dormitory dorm = new Dormitory();
        dorm.setOccupantsGender(Character.Gender.MALE);
        elf.setTirednessStatus(50);
        dorm.welcome(elf);
        dorm.tick();
        assertEquals(Character.INITIAL_MAGIC + 1, elf.getXmasMagicStatus());
        assertEquals(51, elf.getTirednessStatus());
    }

    @Test
    void everyoneInsideIsAffected() throws Exception {
        Elf other = new Elf("Tinsel", Character.Gender.FEMALE, 90);
        school.welcome(elf);
        school.welcome(other);
        school.tick();
        assertEquals(Character.INITIAL_MAGIC + 1, elf.getXmasMagicStatus());
        assertEquals(Character.INITIAL_MAGIC + 1, other.getXmasMagicStatus());
    }

    @Test
    void emptyBuildingDoesNothing() {
        assertDoesNotThrow(school::tick);
    }

    @Test
    void activitiesNeverExceedBounds() throws Exception {
        elf.setXmasMagicStatus(100);
        elf.setTirednessStatus(0);
        school.welcome(elf);
        school.tick();
        assertEquals(Character.MAX_STAT, elf.getXmasMagicStatus());
        assertEquals(Character.MIN_STAT, elf.getTirednessStatus());
    }

    @Test
    void hooksAreCalled() throws Exception {
        Probe probe = new Probe(5);
        probe.welcome(elf);
        assertEquals(1, probe.arrivals);
        probe.tick();
        assertEquals(1, probe.presences);
        assertTrue(probe.removeCharacter(elf));
        assertEquals(1, probe.departures);
    }

    @Test
    void removeCharacterOnAbsentCharacterDoesNothing() {
        Probe probe = new Probe(5);
        assertFalse(probe.removeCharacter(elf));
        assertEquals(0, probe.departures);
    }

    @Test
    void presentCharactersViewIsReadOnly() {
        assertThrows(UnsupportedOperationException.class, () -> school.getPresentCharacters().add(elf));
    }

    @Test
    void defaultsAndDisplay() throws Exception {
        assertFalse(school.isWorkplace());
        assertTrue(school.isIndoor());
        school.welcome(elf);
        assertTrue(school.toString().contains("École de magie"));
        assertTrue(school.toString().contains("1/20"));
        assertDoesNotThrow(school::display);
    }
}