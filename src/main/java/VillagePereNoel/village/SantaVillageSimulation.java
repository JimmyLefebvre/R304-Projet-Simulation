package VillagePereNoel.village;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.simulation.Simulation;

/**
 * Simulation du village du Père Noël, jouée au tour par tour dans la console.
 *
 * <p>À chaque tour : des événements aléatoires frappent le village, les bâtiments agissent sur
 * leurs occupants, puis la main passe au Père Noël (l'utilisateur) grâce à {@link SantaMenu}.
 * La partie est gagnée quand la magie de Noël moyenne atteint {@link #WIN_AVERAGE_MAGIC}
 * (la tournée du Père Noël peut alors partir), perdue quand elle tombe à
 * {@link #LOSE_AVERAGE_MAGIC} ou si la veille de Noël arrive après {@link #MAX_TURNS} tours.
 */
public class SantaVillageSimulation implements Simulation {

    /** Issue d'une partie. */
    public enum Outcome { WON, LOST, QUIT }

    /** Magie moyenne par personnage à partir de laquelle la partie est gagnée. */
    public static final int WIN_AVERAGE_MAGIC = 76;
    /** Magie moyenne par personnage à partir de laquelle la partie est perdue. */
    public static final int LOSE_AVERAGE_MAGIC = 25;
    /** Nombre de tours avant la veille de Noël. */
    public static final int MAX_TURNS = 30;
    /** Nombre d'événements aléatoires par tour. */
    public static final int EVENTS_PER_TURN = 3;

    private final Scanner in;
    private final PrintStream out;

    /** Crée la simulation branchée sur le clavier et la console. */
    public SantaVillageSimulation() {
        this(new Scanner(System.in), System.out);
    }

    /**
     * Crée la simulation avec une entrée et une sortie choisies (utile pour les tests).
     *
     * @param in  source des choix de l'utilisateur
     * @param out destination des messages
     */
    public SantaVillageSimulation(Scanner in, PrintStream out) {
        this.in = in;
        this.out = out;
    }

    @Override
    public String getName() {
        return "Village du Père Noël";
    }

    @Override
    public void start() {
        play(SantaVillage.createDefault());
    }

    /**
     * Joue une partie sur le village donné.
     *
     * @param village village à simuler
     * @return l'issue de la partie
     */
    public Outcome play(SantaVillage village) {
        SantaMenu menu = new SantaMenu(village, in, out);
        out.println("=== " + getName() + " ===");
        out.println("Objectif : atteindre " + WIN_AVERAGE_MAGIC + " de magie de Noël en moyenne en "
                + MAX_TURNS + " tours, sans tomber à " + LOSE_AVERAGE_MAGIC + ".");

        for (int turn = 1; turn <= MAX_TURNS; turn++) {
            village.getSantaClaus().resetActions();
            runTurn(village);
            showSummary(village, turn);

            Outcome outcome = evaluate(village);
            if (outcome != null) {
                announce(outcome);
                return outcome;
            }
            if (!menu.playTurn()) {
                out.println("Partie abandonnée.");
                return Outcome.QUIT;
            }
        }
        announce(Outcome.LOST);
        return Outcome.LOST;
    }

    /**
     * Juge l'état du village.
     *
     * @return {@link Outcome#WON}, {@link Outcome#LOST}, ou {@code null} si la partie continue
     */
    public Outcome evaluate(SantaVillage village) {
        int population = CharactersList.getInstance().size();
        if (population == 0) {
            return Outcome.LOST;
        }
        int average = getAverageMagic(village);
        if (average >= WIN_AVERAGE_MAGIC) {
            return Outcome.WON;
        }
        if (average <= LOSE_AVERAGE_MAGIC) {
            return Outcome.LOST;
        }
        return null;
    }

    public int getAverageMagic(SantaVillage village) {
        int population = CharactersList.getInstance().size();
        return population == 0 ? 0 : village.getTotalMagic() / population;
    }

    /** Fait passer un tour au village : événements aléatoires, puis activité des bâtiments. */
    public void runTurn(SantaVillage village) {
        village.getSantaClaus().resetActions();
        for (int i = 0; i < EVENTS_PER_TURN; i++) {
            village.applyRandomEvent();
        }
        // Copie : un bâtiment peut retirer un bonhomme de neige fondu pendant le tick.
        for (Building b : new ArrayList<>(village.getBuildings())) {
            b.tick();
        }
    }

    private void showSummary(SantaVillage village, int turn) {
        int population = CharactersList.getInstance().size();
        int average = population == 0 ? 0 : village.getTotalMagic() / population;
        out.println();
        out.println("===== Tour " + turn + "/" + MAX_TURNS + " =====");
        out.println("Personnages : " + population + " | magie totale : " + village.getTotalMagic()
                + " | moyenne : " + average + " (victoire à " + WIN_AVERAGE_MAGIC
                + ", défaite à " + LOSE_AVERAGE_MAGIC + ")");
        List<Building> dirty = new ArrayList<>();
        for (Building b : village.getBuildings()) {
            if (b.getCleanlinessLevel() == Building.Cleanliness.BAD) {
                dirty.add(b);
            }
        }
        if (!dirty.isEmpty()) {
            out.println("Bâtiments sales : " + dirty);
        }
    }

    private void announce(Outcome outcome) {
        if (outcome == Outcome.WON) {
            out.println("Victoire ! La magie de Noël est au sommet : la tournée du Père Noël peut commencer !");
        } else {
            out.println("Défaite... La magie de Noël est trop faible : Noël est compromis.");
        }
    }
}
