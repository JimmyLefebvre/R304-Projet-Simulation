package VillagePereNoel.utils;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Vérifie le tri par fusion, y compris les listes limites et la stabilité.
 */
class MergeSortTest {

    @Test
    void sortsIntegers() {
        List<Integer> l = new ArrayList<>(List.of(5, 2, 9, 1, 5, 6));
        MergeSort.sort(l, Comparator.naturalOrder());
        assertEquals(List.of(1, 2, 5, 5, 6, 9), l);
    }

    @Test
    void emptyAndSingleListAreUnchanged() {
        List<Integer> empty = new ArrayList<>();
        MergeSort.sort(empty, Comparator.naturalOrder());
        assertTrue(empty.isEmpty());
        List<Integer> one = new ArrayList<>(List.of(3));
        MergeSort.sort(one, Comparator.naturalOrder());
        assertEquals(List.of(3), one);
    }

    @Test
    void isStable() {
        List<String> l = new ArrayList<>(List.of("bb", "a", "cc", "d"));
        MergeSort.sort(l, Comparator.comparingInt(String::length));
        assertEquals(List.of("a", "d", "bb", "cc"), l);
    }
}