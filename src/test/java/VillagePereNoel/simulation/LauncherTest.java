package VillagePereNoel.simulation;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Vérifie le menu des simulations, la sélection et la gestion des entrées invalides ou terminées.
 */
class LauncherTest {

    @Test
    void zeroQuitsWithoutStartingASimulation() {
        FakeSimulation simulation = new FakeSimulation("Village");
        ByteArrayOutputStream output = run("0", List.of(simulation));

        assertEquals(0, simulation.startCalls);
        assertTrue(output.toString().contains("Au revoir"));
    }

    @Test
    void selectedSimulationStartsOnceAndMenuIsRedisplayed() {
        FakeSimulation simulation = new FakeSimulation("Village");
        ByteArrayOutputStream output = run("1\n0", List.of(simulation));

        assertEquals(1, simulation.startCalls);
        assertEquals(2, occurrences(output.toString(), "=== Simulations ==="));
    }

    @Test
    void secondChoiceStartsOnlySecondSimulation() {
        FakeSimulation first = new FakeSimulation("Village");
        FakeSimulation second = new FakeSimulation("Colonie");

        run("2\n0", List.of(first, second));

        assertEquals(0, first.startCalls);
        assertEquals(1, second.startCalls);
    }

    @Test
    void invalidInputsShowAnErrorAndRedisplayTheMenu() {
        FakeSimulation simulation = new FakeSimulation("Village");
        ByteArrayOutputStream output = run("abc\n\n-1\n99\n0", List.of(simulation));
        String text = output.toString();

        assertEquals(0, simulation.startCalls);
        assertEquals(4, occurrences(text, "Erreur :"));
        assertEquals(5, occurrences(text, "=== Simulations ==="));
    }

    @Test
    void endOfInputQuitsCleanly() {
        FakeSimulation simulation = new FakeSimulation("Village");
        ByteArrayOutputStream output = run("1", List.of(simulation));

        assertTrue(output.toString().contains("Votre choix"));
        assertEquals(1, simulation.startCalls);
        assertEquals(2, occurrences(output.toString(), "=== Simulations ==="));
    }

    @Test
    void emptyListDisplaysQuitOptionAndCanQuit() {
        ByteArrayOutputStream output = run("0", List.of());
        String text = output.toString();

        assertTrue(text.contains("0. Quitter"));
        assertFalse(text.contains("1."));
        assertTrue(text.contains("Au revoir"));
        assertEquals(1, occurrences(text, "=== Simulations ==="));
    }

    @Test
    void menuDisplaysEachSimulationNameAtItsPosition() {
        ByteArrayOutputStream output = run("0", List.of(
                new FakeSimulation("Village"), new FakeSimulation("Colonie")));
        String text = output.toString();

        assertTrue(text.contains("1. Village"));
        assertTrue(text.contains("2. Colonie"));
    }

    private static ByteArrayOutputStream run(String input, List<Simulation> simulations) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Launcher.run(new Scanner(input), new PrintStream(output), simulations);
        return output;
    }

    private static int occurrences(String text, String value) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(value, index)) >= 0) {
            count++;
            index += value.length();
        }
        return count;
    }

    private static final class FakeSimulation implements Simulation {
        private final String name;
        private int startCalls;

        private FakeSimulation(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public void start() {
            startCalls++;
        }
    }
}
