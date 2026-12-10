package VillagePereNoel.Characters.humanoids;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Character.Gender;
import VillagePereNoel.Characters.humanoids.Elf;

/**
 * Vérifie l'initialisation et les opérations élémentaires d'un lutin.
 */
class ElfTest {

    private Elf elve;

    @BeforeEach
    void setUp() {
        elve = new Elf("Jingle", Character.Gender.MALE, 120);
    }

    @Test
    void constructorInitialisesStatusesTo100() {
        assertEquals("Jingle", elve.getName());
        assertEquals(120, elve.getAge());
        assertEquals(100, elve.getHungerStatus());
        assertEquals(100, elve.getTirednessStatus());
        assertEquals(Character.INITIAL_MAGIC, elve.getXmasMagicStatus());
        assertFalse(elve.isResting());
    }

    @Test
    void toStringContainsName() {
        assertTrue(elve.toString().contains("Jingle"));
    }

    @Test
    void settersUpdateState() {
        elve.setHungerStatus(40);
        elve.setResting(true);
        assertEquals(40, elve.getHungerStatus());
        assertTrue(elve.isResting());
    }

    @Test
    void moveToNullDoesNotChangePosition() throws Exception {
        elve.moveTo(null);
        assertNull(elve.getPosition());
    }
}
