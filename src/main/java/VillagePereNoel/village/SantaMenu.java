package VillagePereNoel.village;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.BuildingNotCleanableException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;
import VillagePereNoel.exceptions.NoActionLeftException;
import VillagePereNoel.exceptions.VillageExceptions;

/**
 * Menu en console qui permet à l'utilisateur de diriger le Père Noël pendant son tour.
 *
 * <p>Le Père Noël dispose d'un nombre limité d'actions par tour ({@link SantaClaus#MAX_ACTIONS_PER_TURN}) :
 * examiner un bâtiment, demander son entretien ou transférer un personnage. Les consultations
 * (nombre de personnages, liste des personnages) sont gratuites. Le menu lit les choix dans
 * le {@link Scanner} fourni et écrit ses messages dans le {@link PrintStream} fourni, ce qui
 * permet de le tester sans clavier.
 */
public class SantaMenu {

    private static final int END_TURN = 0;
    private static final int EXAMINE = 1;
    private static final int MAINTENANCE = 2;
    private static final int TRANSFER = 3;
    private static final int COUNT_CHARACTERS = 4;
    private static final int LIST_CHARACTERS = 5;
    private static final int QUIT = 9;

    private static final int CANCELLED = -1;

    private final SantaVillage village;
    private final Scanner in;
    private final PrintStream out;

    /**
     * Crée le menu du Père Noël.
     *
     * @param village village dirigé par le Père Noël
     * @param in      source des choix de l'utilisateur, qui n'est pas fermée par le menu
     * @param out     destination des messages du menu
     * @throws IllegalArgumentException si l'un des arguments est nul
     */
    public SantaMenu(SantaVillage village, Scanner in, PrintStream out) {
        if (village == null || in == null || out == null) {
            throw new IllegalArgumentException("Le village, l'entrée et la sortie sont obligatoires.");
        }
        this.village = village;
        this.in = in;
        this.out = out;
    }

    /**
     * Fait jouer le tour du Père Noël : le menu se répète jusqu'à ce que l'utilisateur termine
     * son tour, quitte la partie, que l'entrée soit épuisée ou que les actions soient toutes utilisées.
     *
     * @return {@code true} si la partie continue, {@code false} si l'utilisateur quitte
     *         (ou si l'entrée est terminée)
     */
    public boolean playTurn() {
        SantaClaus santa = village.getSantaClaus();
        try {
            while (santa.getActionsLeft() > 0) {
                showMenu(santa.getActionsLeft());
                switch (readNumber("Votre choix : ")) {
                    case END_TURN -> {
                        return true;
                    }
                    case EXAMINE -> examine();
                    case MAINTENANCE -> maintenance();
                    case TRANSFER -> transfer();
                    case COUNT_CHARACTERS -> village.displayCharacterCount();
                    case LIST_CHARACTERS -> village.displayAllCharacters();
                    case QUIT -> {
                        return false;
                    }
                    default -> out.println("Erreur : choix hors intervalle.");
                }
            }
            out.println("Le Père Noël n'a plus d'action pour ce tour.");
            return true;
        } catch (NoSuchElementException endOfInput) {
            out.println();
            return false;
        }
    }

    private void showMenu(int actionsLeft) {
        out.println();
        out.println("--- Tour du Père Noël (actions restantes : " + actionsLeft + ") ---");
        out.println("1. Examiner un bâtiment");
        out.println("2. Demander l'entretien d'un bâtiment");
        out.println("3. Transférer un personnage");
        out.println("4. Afficher le nombre de personnages");
        out.println("5. Afficher tous les personnages");
        out.println("0. Terminer le tour");
        out.println("9. Quitter la simulation");
    }

    // ---------- actions du Père Noël ----------

    private void examine() {
        Building building = chooseBuilding("Quel bâtiment examiner ?", village.getBuildings());
        if (building == null) {
            return;
        }
        try {
            village.getSantaClaus().examine(building);
        } catch (NoActionLeftException e) {
            out.println("Impossible : " + e.getMessage());
        }
    }

    private void maintenance() {
        Building building = chooseBuilding("Quel bâtiment faire entretenir ?", village.getBuildings());
        if (building == null) {
            return;
        }
        try {
            village.getSantaClaus().requestMaintenance(building);
            out.println(building.getName() + " a été nettoyé.");
        } catch (VillageExceptions | NoActionLeftException | BuildingNotCleanableException e) {
            out.println("Impossible : " + e.getMessage());
        }
    }

    private void transfer() {
        List<Building> occupied = new ArrayList<>();
        for (Building b : village.getBuildings()) {
            if (b.getNbPresentCharacters() > 0) {
                occupied.add(b);
            }
        }
        Building from = chooseBuilding("Depuis quel bâtiment ?", occupied);
        if (from == null) {
            return;
        }
        Character character = chooseCharacter("Quel personnage déplacer ?", from.getPresentCharacters());
        if (character == null) {
            return;
        }
        Building to = chooseBuilding("Vers quel bâtiment ?", village.getBuildings());
        if (to == null) {
            return;
        }
        try {
            village.getSantaClaus().transfer(character, from, to);
            out.println(character.getName() + " est maintenant dans " + to.getName() + ".");
        } catch (VillageExceptions | NoActionLeftException
                 | ForbiddenCharacterException | BuildingFullException e) {
            out.println("Impossible : " + e.getMessage());
        }
    }

    // ---------- saisies ----------

    private Building chooseBuilding(String title, List<Building> candidates) {
        List<String> labels = new ArrayList<>();
        for (Building b : candidates) {
            labels.add(b.toString());
        }
        int index = chooseIndex(title, labels);
        return index == CANCELLED ? null : candidates.get(index);
    }

    private Character chooseCharacter(String title, List<Character> candidates) {
        List<Character> snapshot = new ArrayList<>(candidates);
        List<String> labels = new ArrayList<>();
        for (Character c : snapshot) {
            labels.add(c.getName() + " (" + c.getClass().getSimpleName() + ")");
        }
        int index = chooseIndex(title, labels);
        return index == CANCELLED ? null : snapshot.get(index);
    }

    /**
     * Affiche une liste numérotée à partir de 1 et lit le choix de l'utilisateur.
     *
     * @return l'indice du choix dans la liste, ou {@link #CANCELLED} si l'utilisateur annule ou si la liste est vide
     */
    private int chooseIndex(String title, List<String> labels) {
        if (labels.isEmpty()) {
            out.println("Il n'y a rien à choisir.");
            return CANCELLED;
        }
        out.println(title);
        for (int i = 0; i < labels.size(); i++) {
            out.printf("%d. %s%n", i + 1, labels.get(i));
        }
        out.println("0. Annuler");
        while (true) {
            int number = readNumber("Votre choix : ");
            if (number == 0) {
                return CANCELLED;
            }
            if (number >= 1 && number <= labels.size()) {
                return number - 1;
            }
            out.println("Erreur : choix hors intervalle.");
        }
    }

    /**
     * Lit un entier, en redemandant tant que la saisie n'est pas un nombre.
     *
     * @throws NoSuchElementException si l'entrée est terminée
     */
    private int readNumber(String prompt) {
        while (true) {
            out.print(prompt);
            String line = in.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                out.println("Erreur : veuillez saisir un nombre valide.");
            }
        }
    }
}
