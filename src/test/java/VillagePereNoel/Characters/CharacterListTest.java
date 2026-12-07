package VillagePereNoel.Characters;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.humanoids.Child;

class CharactersListTest {

    private final CharactersList list = CharactersList.getInstance();
    private Child child;

    @BeforeEach
    void setUp() {
        child = new Child("Lea", Character.Gender.FEMALE, 8);
    }

    @AfterEach
    void cleanUp() {
        list.remove(child);
    }

    @Test
    void getInstanceAlwaysReturnsTheSameList() {
        assertSame(CharactersList.getInstance(), CharactersList.getInstance());
    }

    @Test
    void addStoresCharacter() {
        list.add(child);
        assertTrue(list.getValue().contains(child));
    }

    @Test
    void addIgnoresNull() {
        int before = list.getValue().size();
        list.add(null);
        assertEquals(before, list.getValue().size());
    }

    @Test
    void removeReportsWhetherItFoundTheCharacter() {
        list.add(child);
        assertTrue(list.remove(child));
        assertFalse(list.remove(child));
    }

    @Test
    void getValueIsReadOnly() {
        assertThrows(UnsupportedOperationException.class, () -> list.getValue().add(child));
    }

    @Test
    void getValueIsASnapshot() {
        List<Character> snapshot = list.getValue();
        list.add(child);
        assertFalse(snapshot.contains(child));
    }
}