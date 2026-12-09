package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.exceptions.BuildingNotCleanableException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

class NoGuestBuildingsTest {

    @Test
    void singletonsReturnTheSameInstance() {
        assertSame(ClockTower.getInstance(), ClockTower.getInstance());
        assertSame(SantaClausHouse.getInstance(), SantaClausHouse.getInstance());
    }

    @Test
    void nobodyCanEnter() {
        Elf elf = new Elf("Jingle", Character.Gender.MALE, 120);
        Building[] closed = { ClockTower.getInstance(), SantaClausHouse.getInstance(), new Warehouse() };
        for (Building b : closed) {
            assertThrows(ForbiddenCharacterException.class, () -> b.welcome(elf));
            assertEquals(0, b.getNbPresentCharacters());
        }
    }

    @Test
    void warehouseStartsEmptyWithItsCap() {
        Warehouse w = new Warehouse();
        assertTrue(w.getStock().isEmpty());
        assertEquals(50, w.getMaxQuantityPerFood());
    }

    @Test
    void warehouseCannotBeCleanedWhenClean() {
        assertThrows(BuildingNotCleanableException.class, () -> new Warehouse().clean());
    }

    @Test
    void clockTowerKeepsItsMagicTotal() {
        ClockTower t = ClockTower.getInstance();
        t.setTotalChristmasMagic(42);
        assertEquals(42, t.getTotalChristmasMagic());
        t.setTotalChristmasMagic(0);
    }
}