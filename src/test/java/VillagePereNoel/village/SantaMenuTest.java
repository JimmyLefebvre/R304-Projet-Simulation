package VillagePereNoel.village;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.buildings.Confectionery;
import VillagePereNoel.buildings.Workshop;

/**
 * Vérifie le menu du Père Noël : navigation, saisies invalides, quota d'actions et effets
 * des trois actions (examiner, entretenir, transférer).
 */
class SantaMenuTest {

    private static final int MAX = SantaClaus.MAX_ACTIONS_PER_TURN;

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream captured;
    private PrintStream out;
    private SantaVillage village;
    private SantaClaus santa;

    @BeforeEach
    void setUp() {
        captured = new ByteArrayOutputStream();
        out = new PrintStream(captured, true);
        // Les bâtiments affichent leurs informations sur System.out : on capture aussi cette sortie.
        System.setOut(out);
        village = SantaVillage.createDefault();
        santa = SantaClaus.getInstance();
        santa.resetActions();
    }

    @AfterEach
    void restoreOut() {
        System.setOut(originalOut);
    }

    private boolean play(String input) {
        return new SantaMenu(village, new Scanner(input), out).playTurn();
    }

    private String output() {
        return captured.toString();
    }

    /** Numéro (à partir de 1) du premier bâtiment du type donné dans les listes du menu. */
    private int numberOf(Class<? extends Building> type) {
        for (int i = 0; i < village.getBuildings().size(); i++) {
            if (type.isInstance(village.getBuildings().get(i))) {
                return i + 1;
            }
        }
        throw new AssertionError("Aucun bâtiment de type " + type.getSimpleName());
    }

    private Character characterNamed(String name) {
        return CharactersList.getInstance().getAll().stream()
                .filter(c -> c.getName().equals(name))
                .findFirst()
                .orElseThrow();
    }

    // ---------- construction ----------

    @Test
    void constructorRefusesNullArguments() {
        Scanner in = new Scanner("");
        assertThrows(IllegalArgumentException.class, () -> new SantaMenu(null, in, out));
        assertThrows(IllegalArgumentException.class, () -> new SantaMenu(village, null, out));
        assertThrows(IllegalArgumentException.class, () -> new SantaMenu(village, in, null));
    }

    // ---------- navigation ----------

    @Test
    void zeroEndsTheTurnAndTheGameContinues() {
        assertTrue(play("0\n"));
        assertTrue(output().contains("actions restantes : " + MAX));
        assertEquals(MAX, santa.getActionsLeft());
    }

    @Test
    void nineQuitsTheSimulation() {
        assertFalse(play("9\n"));
    }

    @Test
    void endOfInputQuitsCleanly() {
        assertFalse(play(""));
    }

    @Test
    void invalidInputsShowAnErrorAndTheMenuKeepsGoing() {
        assertTrue(play("abc\n\n42\n-3\n0\n"));
        String text = output();
        assertEquals(2, text.split("veuillez saisir un nombre valide", -1).length - 1);
        assertEquals(2, text.split("choix hors intervalle", -1).length - 1);
    }

    // ---------- consultations gratuites ----------

    @Test
    void countingAndListingCharactersCostNothing() {
        assertTrue(play("4\n5\n0\n"));
        assertEquals(MAX, santa.getActionsLeft());
        assertTrue(output().contains("Le nombre de personnages dans le village : 17"));
        assertTrue(output().contains("Buddy"));
    }

    // ---------- examiner ----------

    @Test
    void examiningABuildingConsumesOneActionAndDisplaysIt() {
        assertTrue(play("1\n" + numberOf(Confectionery.class) + "\n0\n"));
        assertEquals(MAX - 1, santa.getActionsLeft());
        assertTrue(output().contains("Bâtiment : Confiserie"));
    }

    @Test
    void cancellingAChoiceConsumesNoAction() {
        assertTrue(play("1\n0\n0\n"));
        assertEquals(MAX, santa.getActionsLeft());
    }

    @Test
    void theTurnEndsByItselfWhenEveryActionIsUsed() {
        // Trois examens : le menu rend la main sans attendre le "0".
        assertTrue(play("1\n1\n1\n1\n1\n1\n"));
        assertEquals(0, santa.getActionsLeft());
        assertTrue(output().contains("n'a plus d'action"));
    }

    // ---------- entretien ----------

    @Test
    void maintenanceOfACleanBuildingIsRefusedAndKeepsTheAction() {
        assertTrue(play("2\n" + numberOf(Confectionery.class) + "\n0\n"));
        assertEquals(MAX, santa.getActionsLeft());
        assertTrue(output().contains("Impossible"));
    }

    @Test
    void maintenanceOfADirtyEmptyBuildingCleansItAndConsumesTheAction() {
        Building empty = village.getBuildings().stream()
                .filter(b -> b.getNbPresentCharacters() == 0 && !(b instanceof VillagePereNoel.buildings.Warehouse))
                .findFirst()
                .orElseThrow();
        empty.setCleanlinessLevel(Building.Cleanliness.BAD);
        int number = village.getBuildings().indexOf(empty) + 1;

        assertTrue(play("2\n" + number + "\n0\n"));

        assertEquals(Building.Cleanliness.GOOD, empty.getCleanlinessLevel());
        assertEquals(MAX - 1, santa.getActionsLeft());
        assertTrue(output().contains("a été nettoyé"));
    }

    // ---------- transfert ----------

    @Test
    void transferMovesTheCharacterAndConsumesOneAction() {
        Character buddy = characterNamed("Buddy");
        Building from = buddy.getPosition();
        assertNotNull(from);

        int fromNumber = occupiedNumber(from);
        int buddyNumber = from.getPresentCharacters().indexOf(buddy) + 1;
        int toNumber = numberOf(Confectionery.class);

        assertTrue(play("3\n" + fromNumber + "\n" + buddyNumber + "\n" + toNumber + "\n0\n"));

        assertInstanceOf(Confectionery.class, buddy.getPosition());
        assertFalse(from.getPresentCharacters().contains(buddy));
        assertEquals(MAX - 1, santa.getActionsLeft());
    }

    @Test
    void transferToAForbiddenBuildingFailsAndKeepsEverythingInPlace() {
        Character buddy = characterNamed("Buddy");
        Building from = buddy.getPosition();

        int fromNumber = occupiedNumber(from);
        int buddyNumber = from.getPresentCharacters().indexOf(buddy) + 1;
        int toNumber = numberOf(Workshop.class);

        assertTrue(play("3\n" + fromNumber + "\n" + buddyNumber + "\n" + toNumber + "\n0\n"));

        assertSame(from, buddy.getPosition());
        assertEquals(MAX, santa.getActionsLeft());
        assertTrue(output().contains("Impossible"));
    }

    @Test
    void transferToTheSameBuildingIsRefused() {
        Character buddy = characterNamed("Buddy");
        Building from = buddy.getPosition();

        int fromNumber = occupiedNumber(from);
        int buddyNumber = from.getPresentCharacters().indexOf(buddy) + 1;
        int toNumber = village.getBuildings().indexOf(from) + 1;

        assertTrue(play("3\n" + fromNumber + "\n" + buddyNumber + "\n" + toNumber + "\n0\n"));

        assertSame(from, buddy.getPosition());
        assertEquals(MAX, santa.getActionsLeft());
        assertTrue(output().contains("Impossible"));
    }

    /** Numéro de {@code building} dans la liste des bâtiments occupés proposée par le menu. */
    private int occupiedNumber(Building building) {
        int number = 0;
        for (Building b : village.getBuildings()) {
            if (b.getNbPresentCharacters() > 0) {
                number++;
            }
            if (b == building) {
                return number;
            }
        }
        throw new AssertionError("Bâtiment introuvable");
    }
}
