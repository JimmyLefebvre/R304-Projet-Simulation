package VillagePereNoel.village;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.simulation.Simulation;
import VillagePereNoel.village.SantaVillageSimulation.Outcome;

/**
 * Vérifie la boucle de la simulation : victoire, défaite, abandon, durée maximale
 * et robustesse face aux événements aléatoires.
 */
class SantaVillageSimulationTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream captured;
    private PrintStream out;

    @BeforeEach
    void setUp() {
        captured = new ByteArrayOutputStream();
        out = new PrintStream(captured, true);
        System.setOut(out);
    }

    @AfterEach
    void restoreOut() {
        System.setOut(originalOut);
    }

    private SantaVillageSimulation simulationWith(String input) {
        return new SantaVillageSimulation(new Scanner(input), out);
    }

    private static void setEveryonesMagic(int value) {
        for (Character c : CharactersList.getInstance().getAll()) {
            c.setXmasMagicStatus(value);
        }
    }

    // ---------- identité ----------

    @Test
    void isASimulationWithAName() {
        Simulation simulation = simulationWith("");
        assertEquals("Village du Père Noël", simulation.getName());
    }

    // ---------- jugement de la partie ----------

    @Test
    void averageAtTheWinThresholdWins() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(SantaVillageSimulation.WIN_AVERAGE_MAGIC);
        assertEquals(Outcome.WON, simulationWith("").evaluate(village));
    }

    @Test
    void averageJustBelowTheWinThresholdKeepsPlaying() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(SantaVillageSimulation.WIN_AVERAGE_MAGIC - 1);
        assertNull(simulationWith("").evaluate(village));
    }

    @Test
    void averageAtTheLoseThresholdLoses() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(SantaVillageSimulation.LOSE_AVERAGE_MAGIC);
        assertEquals(Outcome.LOST, simulationWith("").evaluate(village));
    }

    @Test
    void averageJustAboveTheLoseThresholdKeepsPlaying() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(SantaVillageSimulation.LOSE_AVERAGE_MAGIC + 1);
        assertNull(simulationWith("").evaluate(village));
    }

    @Test
    void aVillageWithoutAnyoneIsLost() {
        SantaVillage village = SantaVillage.createDefault();
        CharactersList.getInstance().clear();
        assertEquals(Outcome.LOST, simulationWith("").evaluate(village));
    }

    // ---------- déroulement ----------

    @Test
    @Timeout(20)
    void aVillageFullOfMagicWinsWithoutAskingTheUser() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(100);

        Outcome outcome = simulationWith("").play(village);

        assertEquals(Outcome.WON, outcome);
        assertTrue(captured.toString().contains("Victoire"));
    }

    @Test
    @Timeout(20)
    void aVillageWithoutMagicLosesWithoutAskingTheUser() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(0);

        Outcome outcome = simulationWith("").play(village);

        assertEquals(Outcome.LOST, outcome);
        assertTrue(captured.toString().contains("Défaite"));
    }

    @Test
    @Timeout(20)
    void theUserCanQuitDuringTheirTurn() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(50);

        assertEquals(Outcome.QUIT, simulationWith("9\n").play(village));
        assertTrue(captured.toString().contains("Partie abandonnée"));
    }

    @Test
    @Timeout(20)
    void endOfInputIsTreatedAsQuitting() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(50);

        assertEquals(Outcome.QUIT, simulationWith("").play(village));
    }

    @Test
    @Timeout(30)
    void anIdleSantaEndsTheGameWithinTheTurnLimitWithoutCrashing() {
        SantaVillage village = SantaVillage.createDefault();

        Outcome outcome = simulationWith("0\n".repeat(SantaVillageSimulation.MAX_TURNS + 5)).play(village);

        assertNotEquals(Outcome.QUIT, outcome);
        int turnsPlayed = captured.toString().split("===== Tour ", -1).length - 1;
        assertTrue(turnsPlayed >= 1 && turnsPlayed <= SantaVillageSimulation.MAX_TURNS);
    }

    @Test
    @Timeout(30)
    void santasActionsAreRestoredAtEveryTurn() {
        SantaVillage village = SantaVillage.createDefault();
        setEveryonesMagic(50);
        // Trois examens consomment tout le quota du premier tour, puis on quitte au deuxième.
        simulationWith("1\n1\n1\n1\n1\n1\n9\n").play(village);

        String text = captured.toString();
        assertTrue(text.contains("actions restantes : " + SantaClaus.MAX_ACTIONS_PER_TURN));
        assertTrue(text.contains("Partie abandonnée"));
    }

    // ---------- point d'entrée ----------

    @Test
    @Timeout(20)
    void startBuildsTheDefaultVillageAndPlaysIt() {
        simulationWith("9\n").start();

        // Une rencontre funèbre peut déjà faire une victime par événement du premier tour.
        int population = CharactersList.getInstance().size();
        assertTrue(population <= 17 && population >= 17 - SantaVillageSimulation.EVENTS_PER_TURN);
        assertTrue(captured.toString().contains("=== Village du Père Noël ==="));
    }
}
