package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.BuildingNotCleanableException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

/**
 * Vérifie l'accueil, les cycles de présence et l'entretien du bâtiment de base.
 */
class BuildingTest {

    static class Probe extends Building {
        boolean allowed = true;
        int arrivals;
        int departures;
        int presences;

        Probe(int capacity) { super("Probe", 10, capacity); }

        @Override public boolean isAllowed(Character c) { return allowed; }
        @Override protected void onPresence(Character c) {
            presences++;
            c.increaseMagic(1);
            c.changeTiredness(-1);
        }
        @Override protected void onArrival(Character c) { arrivals++; }
        @Override protected void onDeparture(Character c) { departures++; }
    }

    private Probe probe;
    private Elf elf;

    @BeforeEach
    void setUp() {
        probe = new Probe(5);
        elf = new Elf("Jingle", Character.Gender.MALE, 120);
    }

    @Test
    void welcomeAddsCharacter() throws Exception {
        probe.welcome(elf);
        assertEquals(1, probe.getNbPresentCharacters());
        assertTrue(probe.getPresentCharacters().contains(elf));
    }

    @Test
    void welcomeRefusesWhenFull() throws Exception {
        Probe small = new Probe(1);
        small.welcome(elf);
        Elf other = new Elf("Tinsel", Character.Gender.FEMALE, 90);
        assertThrows(BuildingFullException.class, () -> small.welcome(other));
        assertEquals(1, small.getNbPresentCharacters());
        assertTrue(small.isFull());
    }

    @Test
    void welcomeRefusesForbiddenCharacter() {
        probe.allowed = false;
        assertThrows(ForbiddenCharacterException.class, () -> probe.welcome(elf));
    }

    @Test
    void forbiddenIsCheckedBeforeCapacity() {
        Probe empty = new Probe(0);
        empty.allowed = false;
        assertThrows(ForbiddenCharacterException.class, () -> empty.welcome(elf));
    }

    @Test
    void newBuildingIsClean() {
        assertEquals(Building.Cleanliness.GOOD, probe.getCleanlinessLevel());
    }

    @Test
    void dirtyWorsensStepByStep() {
        probe.dirty();
        assertEquals(Building.Cleanliness.CORRECT, probe.getCleanlinessLevel());
        probe.dirty();
        assertEquals(Building.Cleanliness.BAD, probe.getCleanlinessLevel());
        probe.dirty();
        assertEquals(Building.Cleanliness.BAD, probe.getCleanlinessLevel());
    }

    @Test
    void cleanFixesEmptyDirtyBuilding() throws Exception {
        probe.setCleanlinessLevel(Building.Cleanliness.BAD);
        probe.clean();
        assertEquals(Building.Cleanliness.GOOD, probe.getCleanlinessLevel());
    }

    @Test
    void cleanIsRefusedWhenOccupied() throws Exception {
        probe.welcome(elf);
        probe.setCleanlinessLevel(Building.Cleanliness.BAD);
        assertThrows(BuildingNotCleanableException.class, probe::clean);
        assertEquals(Building.Cleanliness.BAD, probe.getCleanlinessLevel());
    }

    @Test
    void cleanIsRefusedWhenNotDirty() {
        assertThrows(BuildingNotCleanableException.class, probe::clean);
        probe.setCleanlinessLevel(Building.Cleanliness.CORRECT);
        assertThrows(BuildingNotCleanableException.class, probe::clean);
    }

    @Test
    void tickCallsOnPresenceForEveryone() throws Exception {
        Elf other = new Elf("Tinsel", Character.Gender.FEMALE, 90);
        probe.welcome(elf);
        probe.welcome(other);
        probe.tick();
        assertEquals(2, probe.presences);
        assertEquals(Character.INITIAL_MAGIC + 1, elf.getXmasMagicStatus());
        assertEquals(99, other.getTirednessStatus());
    }

    @Test
    void emptyBuildingDoesNothing() {
        assertDoesNotThrow(probe::tick);
        assertEquals(0, probe.presences);
    }

    @Test
    void activitiesNeverExceedBounds() throws Exception {
        elf.setXmasMagicStatus(100);
        elf.setTirednessStatus(0);
        probe.welcome(elf);
        probe.tick();
        assertEquals(Character.MAX_STAT, elf.getXmasMagicStatus());
        assertEquals(Character.MIN_STAT, elf.getTirednessStatus());
    }

    @Test
    void hooksAreCalled() throws Exception {
        probe.welcome(elf);
        assertEquals(1, probe.arrivals);
        assertTrue(probe.removeCharacter(elf));
        assertEquals(1, probe.departures);
    }

    @Test
    void removeCharacterOnAbsentCharacterDoesNothing() {
        assertFalse(probe.removeCharacter(elf));
        assertEquals(0, probe.departures);
    }

    @Test
    void presentCharactersViewIsReadOnly() {
        assertThrows(UnsupportedOperationException.class, () -> probe.getPresentCharacters().add(elf));
    }

    @Test
    void defaultsAndDisplay() throws Exception {
        assertFalse(probe.isWorkplace());
        assertTrue(probe.isIndoor());
        probe.welcome(elf);
        assertTrue(probe.toString().contains("Probe"));
        assertTrue(probe.toString().contains("1/5"));
        assertDoesNotThrow(probe::display);
    }
}