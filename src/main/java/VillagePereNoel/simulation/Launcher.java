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

    /**
     * Lance le menu avec la liste des simulations disponibles.
     *
     * @param args arguments de la ligne de commande, non utilisés
     */
    public static void main(String[] args) {
        run(new Scanner(System.in), System.out, buildSimulations());
    }

    /**
     * Construit une liste mutable des simulations du projet.
     *
     * @return liste des simulations, vide tant que leur ajout reste à implémenter
     */
    public static List<Simulation> buildSimulations() {
        List<Simulation> simulation = new ArrayList<>();
        // TODO(simulation)
        // simulation.add(new SantaVillageSimulation());
        // simulation.add(new WerewolfColonySimulation());
        return simulation;
    }

    /**
     * Affiche le menu et exécute les simulations choisies jusqu'à la demande de quitter ou la fin de l'entrée.
     *
     * @param in source des choix, qui n'est pas fermée par cette méthode
     * @param out destination des messages du menu
     * @param simulation simulations proposées dans le menu
     */
    public static void run(Scanner in, PrintStream out, List<Simulation> simulation) {
        while (true) {
            out.println("=== Simulations ===");
            for (int i = 0; i < simulation.size(); i++) {
                out.printf("%d. %s%n", i + 1, simulation.get(i).getName());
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
            if (choice < 1 || choice > simulation.size()) {
                out.println("Erreur : choix hors intervalle.");
                continue;
            }

            simulation.get(choice - 1).start();
        }
    }
}
