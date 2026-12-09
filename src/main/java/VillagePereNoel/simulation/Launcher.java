package VillagePereNoel.simulation;

// TODO(simulations)
// import VillagePereNoel.village.SantaVillageSimulation;
// import VillagePereNoel.werewolves.WerewolfColonySimulation;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Lanceur du menu des simulations.
 */
public class Launcher {

    private Launcher() {
    }

    public static void main(String[] args) {
        run(new Scanner(System.in), System.out, buildSimulations());
    }

    public static List<Simulation> buildSimulations() {
        List<Simulation> simulations = new ArrayList<>();
        // TODO(simulations)
        // simulations.add(new SantaVillageSimulation());
        // simulations.add(new WerewolfColonySimulation());
        return simulations;
    }

    public static void run(Scanner in, PrintStream out, List<Simulation> simulations) {
        while (true) {
            out.println("=== Simulations ===");
            for (int i = 0; i < simulations.size(); i++) {
                out.printf("%d. %s%n", i + 1, simulations.get(i).getName());
            }
            out.println("0. Quitter");
            out.print("Votre choix : ");

            final String line;
            try {
                line = in.nextLine().trim();
            } catch (NoSuchElementException exception) {
                out.println();
                return;
            }

            final int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException exception) {
                out.println("Erreur : veuillez saisir un nombre valide.");
                continue;
            }

            if (choice == 0) {
                out.println("Au revoir !");
                return;
            }
            if (choice < 1 || choice > simulations.size()) {
                out.println("Erreur : choix hors intervalle.");
                continue;
            }

            simulations.get(choice - 1).start();
        }
    }
}
