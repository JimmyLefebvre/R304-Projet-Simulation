package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Vérifie les valeurs initiales et les réglages de l'aire de jeux.
 */
class PlaygroundTest {

    @Test
    void startsOpenWithDefaultCleaningFrequency() {
        Playground p = new Playground();
        assertTrue(p.isOpen());
        assertEquals(2, p.getCleaningFrequency());
    }

    @Test
    void settersUpdateState() {
        Playground p = new Playground();
        p.setOpen(false);
        p.setCleaningFrequency(5);
        assertFalse(p.isOpen());
        assertEquals(5, p.getCleaningFrequency());
    }
}