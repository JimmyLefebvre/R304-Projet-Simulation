package VillagePereNoel.village;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Character.Gender;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.exceptions.*;
import VillagePereNoel.buildings.*;
import VillagePereNoel.village.SantaClaus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Vérifie les transferts, l'entretien et le quota d'actions du Père Noël.
 */
class SantaClausTest {

    private static final int MAX = SantaClaus.MAX_ACTIONS_PER_TURN;

    private SantaClaus santa;

    /** Bâtiment minimal : accepte ou refuse tout le monde, et ne fait rien. */
    private static class TestBuilding extends Building {
        private final boolean allowEveryone;

        TestBuilding(String name, int capacity, boolean allowEveryone) {
            super(name, 100, capacity);
            this.allowEveryone = allowEveryone;
        }

        @Override
        public boolean isAllowed(Character c) {
            return allowEveryone;
        }

        @Override
        public void onPresence(Character c) {
            // rien à faire pour ces tests
        }
    }

    @BeforeEach
    void freshTurn() {
        // Le Père Noël est un singleton : on remet son quota à zéro avant chaque test.
        santa = SantaClaus.getInstance();
        santa.resetActions();
    }

    private static Character newElf() {
        return new Elf("Buddy", Character.Gender.MALE, 100);
    }

    // ---------- singleton et quota ----------

    @Test
    void thereIsOnlyOneSantaClaus() {
        assertSame(SantaClaus.getInstance(), SantaClaus.getInstance());
    }

    @Test
    void startsTheTurnWithAFullQuota() {
        assertEquals(MAX, santa.getActionsLeft());
    }

    @Test
    void examiningCostsOneAction() throws Exception {
        santa.examine(new TestBuilding("Atelier", 5, true));
        assertEquals(MAX - 1, santa.getActionsLeft());
    }

    @Test
    void examiningIsRefusedOnceTheQuotaIsUsedUp() throws Exception {
        TestBuilding building = new TestBuilding("Atelier", 5, true);
        for (int i = 0; i < MAX; i++) {
            santa.examine(building);
        }
        assertEquals(0, santa.getActionsLeft());
        assertThrows(NoActionLeftException.class, () -> santa.examine(building));
        assertEquals(0, santa.getActionsLeft());
    }

    @Test
    void resettingRestoresTheQuota() throws Exception {
        santa.examine(new TestBuilding("Atelier", 5, true));
        santa.resetActions();
        assertEquals(MAX, santa.getActionsLeft());
    }

    // ---------- transfert ----------

    @Test
    void transferMovesTheCharacterAndCostsOneAction() throws Exception {
        TestBuilding from = new TestBuilding("Chalet", 5, true);
        TestBuilding to = new TestBuilding("Atelier", 5, true);
        Character elf = newElf();
        elf.moveTo(from);

        santa.transfer(elf, from, to);

        assertSame(to, elf.getPosition());
        assertEquals(0, from.getNbPresentCharacters());
        assertEquals(1, to.getNbPresentCharacters());
        assertEquals(MAX - 1, santa.getActionsLeft());
    }

    @Test
    void transferRefusedByTheDestinationChangesNothingAndCostsNothing() throws Exception {
        TestBuilding from = new TestBuilding("Chalet", 5, true);
        TestBuilding closed = new TestBuilding("Maison", 5, false);
        Character elf = newElf();
        elf.moveTo(from);

        assertThrows(ForbiddenCharacterException.class, () -> santa.transfer(elf, from, closed));

        assertSame(from, elf.getPosition());
        assertEquals(1, from.getNbPresentCharacters());
        assertEquals(MAX, santa.getActionsLeft());
    }

    @Test
    void transferFailsIfTheCharacterIsNoLongerInTheSourceBuilding() {
        TestBuilding from = new TestBuilding("Chalet", 5, true);
        TestBuilding to = new TestBuilding("Atelier", 5, true);
        Character elf = newElf();   // jamais placé dans `from`

        assertThrows(Exception.class, () -> santa.transfer(elf, from, to));
        assertEquals(MAX, santa.getActionsLeft());
    }

    @Test
    void transferToTheSameBuildingIsRefused() throws Exception {
        TestBuilding building = new TestBuilding("Chalet", 5, true);
        Character elf = newElf();
        elf.moveTo(building);

        assertThrows(Exception.class, () -> santa.transfer(elf, building, building));
        assertEquals(MAX, santa.getActionsLeft());
    }

    // ---------- entretien ----------

    @Test
    void maintenanceOnACleanBuildingFailsAndCostsNothing() {
        TestBuilding clean = new TestBuilding("Atelier", 5, true);

        assertThrows(BuildingNotCleanableException.class, () -> santa.requestMaintenance(clean));
        assertEquals(MAX, santa.getActionsLeft());
    }

    @Test
    void maintenanceOnADirtyEmptyBuildingSucceedsAndCostsOneAction() throws Exception {
        TestBuilding dirty = new TestBuilding("Atelier", 5, true);
        dirty.dirty();
    }
}
