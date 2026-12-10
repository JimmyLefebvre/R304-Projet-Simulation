package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.Food;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.exceptions.BuildingNotCleanableException;

/**
 * Vérifie les bâtiments sans occupants et les opérations de la réserve.
 */
class NoGuestBuildingsTest {

    private final Elf elf = new Elf("Jingle", Character.Gender.MALE, 120);

    @AfterEach
    void cleanUp() {
        CharactersList.getInstance().remove(elf);
    }

    @Test
    void singletonsReturnTheSameInstance() {
        assertSame(ClockTower.getInstance(), ClockTower.getInstance());
        assertSame(SantaClausHouse.getInstance(), SantaClausHouse.getInstance());
    }

    @Test
    void clockTowerSumsTheMagicOfAllCharacters() {
        ClockTower tower = ClockTower.getInstance();
        int before = tower.getTotalMagic();
        CharactersList.getInstance().add(elf);
        assertEquals(before + elf.getXmasMagicStatus(), tower.getTotalMagic());
    }

    @Test
    void clockTowerTimeLooksLikeHHmm() {
        assertTrue(ClockTower.getInstance().getTime().matches("\\d{2}:\\d{2}"));
        assertDoesNotThrow(() -> ClockTower.getInstance().display());
    }

    @Test
    void warehouseStartsEmptyWithItsCap() {
        Warehouse w = new Warehouse();
        assertTrue(w.getStock().isEmpty());
        assertEquals(50, w.getMaxQuantityPerFood());
        assertTrue(w.pickAvailableFood().isEmpty());
    }

    @Test
    void addFoodIsCappedAndReturnsWhatWasStored() {
        Warehouse w = new Warehouse();
        assertEquals(30, w.addFood(Food.COOKIE, 30));
        assertEquals(20, w.addFood(Food.COOKIE, 30));
        assertEquals(0, w.addFood(Food.COOKIE, 5));
        assertEquals(50, w.getQuantity(Food.COOKIE));
        assertEquals(0, w.addFood(Food.CANDY, -3));
    }

    @Test
    void removeFoodReturnsWhatWasRemoved() {
        Warehouse w = new Warehouse();
        w.addFood(Food.OATMEAL, 10);
        assertEquals(4, w.removeFood(Food.OATMEAL, 4));
        assertEquals(6, w.removeFood(Food.OATMEAL, 10));
        assertEquals(0, w.removeFood(Food.OATMEAL, 1));
        assertTrue(w.getStock().isEmpty());
    }

    @Test
    void pickAvailableFoodOnlyReturnsStockedFood() {
        Warehouse w = new Warehouse();
        w.addFood(Food.CANDY, 2);
        assertEquals(Food.CANDY, w.pickAvailableFood().orElseThrow());
    }

    @Test
    void warehouseCanNeverBeCleaned() {
        Warehouse w = new Warehouse();
        assertThrows(BuildingNotCleanableException.class, w::clean);
        w.dirty();
        w.dirty();
        assertThrows(BuildingNotCleanableException.class, w::clean);
    }

    @Test
    void warehouseDisplaysItsStock() {
        Warehouse w = new Warehouse();
        assertDoesNotThrow(w::display);
        w.addFood(Food.COOKIE, 1);
        assertDoesNotThrow(w::display);
    }
}