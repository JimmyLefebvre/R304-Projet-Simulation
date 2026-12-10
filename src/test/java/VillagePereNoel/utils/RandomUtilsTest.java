package VillagePereNoel.utils;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Vérifie les bornes, tirages et validations des fonctions aléatoires.
 */
class RandomUtilsTest {

    @Test
    void chanceBounds() {
        assertFalse(RandomUtils.chance(0));
        assertTrue(RandomUtils.chance(1.1));
    }

    @Test
    void betweenStaysInBounds() {
        for (int i = 0; i < 200; i++) {
            int v = RandomUtils.between(3, 5);
            assertTrue(v >= 3 && v <= 5);
        }
        assertEquals(4, RandomUtils.between(4, 4));
        assertThrows(IllegalArgumentException.class, () -> RandomUtils.between(5, 3));
    }

    @Test
    void pickReturnsAnElementAndRejectsEmpty() {
        List<String> l = List.of("a", "b", "c");
        assertTrue(l.contains(RandomUtils.pick(l)));
        assertThrows(IllegalArgumentException.class, () -> RandomUtils.pick(List.of()));
        assertThrows(IllegalArgumentException.class, () -> RandomUtils.pick(null));
    }

    @Test
    void weightedPickIgnoresZeroWeights() {
        List<String> l = List.of("a", "b");
        for (int i = 0; i < 50; i++) {
            assertEquals("b", RandomUtils.weightedPick(l, s -> s.equals("b") ? 1 : 0));
        }
        assertThrows(IllegalArgumentException.class, () -> RandomUtils.weightedPick(l, s -> 0));
        assertThrows(IllegalArgumentException.class, () -> RandomUtils.weightedPick(List.<String>of(), s -> 1));
    }
}