package VillagePereNoel.village;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.exceptions.*;
/**
 * Le Père Noël, unique (singleton), qui dirige le village.
 *
 * <p>Il dispose d'un nombre limité d'actions par intervalle de temps : examiner un
 * bâtiment, demander son entretien ou transférer un personnage. Le quota est remis
 * à zéro par la simulation à chaque intervalle.
 */
public final class SantaClaus {

    /** Nombre d'actions disponibles à chaque intervalle de temps. */
    public static final int MAX_ACTIONS_PER_TURN = 3;

    private static SantaClaus instance;
    private int actionsLeft = MAX_ACTIONS_PER_TURN;

    private SantaClaus() {}

    /**
     * Renvoie l'unique Père Noël.
     *
     * @return instance partagée du Père Noël
     */
    public static synchronized SantaClaus getInstance() {
        if (instance == null) {
            instance = new SantaClaus();
        }
        return instance;
    }

    /**
     * Affiche les caractéristiques d'un bâtiment et des personnages présents.
     *
     * @param building le bâtiment à examiner
     * @throws IllegalArgumentException si le bâtiment est nul
     * @throws NoActionLeftException si le quota d'actions est épuisé
     */
    public synchronized void examine(Building building) throws NoActionLeftException {
        requireNonNull(building, "bâtiment");
        checkQuota();
        building.display();
        consumeAction();
    }

    /**
     * Demande l'entretien d'un bâtiment. L'action n'est consommée que si l'entretien réussit.
     *
     * @param building le bâtiment à entretenir
     * @throws IllegalArgumentException si le bâtiment est nul
     * @throws VillageExceptions si une erreur générale du village empêche la demande d'entretien
     * @throws NoActionLeftException si aucune action n'est disponible
     * @throws BuildingNotCleanableException si le bâtiment n'est pas vide ou n'est pas sale
     */
    public synchronized void requestMaintenance(Building building) 
    throws VillageExceptions, NoActionLeftException, BuildingNotCleanableException {
        requireNonNull(building, "bâtiment");
        checkQuota();
        building.clean();
        consumeAction();
    }

    /**
     * Déplace un personnage d'un bâtiment vers un autre. L'action n'est consommée
     * que si le transfert réussit.
     *
     * @param character le personnage à déplacer
     * @param from      le bâtiment où il se trouve
     * @param to        le bâtiment de destination
     * @throws IllegalArgumentException si le personnage ou l'un des bâtiments est nul
     * @throws VillageExceptions si les bâtiments sont identiques ou si le personnage n'est plus dans {@code from}
     * @throws NoActionLeftException si aucune action n'est disponible
     * @throws ForbiddenCharacterException si la destination refuse le personnage
     * @throws BuildingFullException si la destination est pleine
     */
    public synchronized void transfer(Character character, Building from, Building to)
            throws VillageExceptions, NoActionLeftException, ForbiddenCharacterException, BuildingFullException {
        requireNonNull(character, "personnage");
        requireNonNull(from, "bâtiment de départ");
        requireNonNull(to, "bâtiment d'arrivée");
        checkQuota();
        if (from == to) {
            throw new VillageExceptions(character.getName() + " est déjà dans " + to.getName() + ".");
        }
        if (character.getPosition() != from) {
            throw new VillageExceptions(character.getName() + " n'est plus dans " + from.getName() + ".");
        }
        character.moveTo(to);
        consumeAction();
    }

    /**
     * Renvoie le nombre d'actions restantes avant le prochain intervalle.
     *
     * @return nombre d'actions encore disponibles
     */
    public synchronized int getActionsLeft() {
        return actionsLeft;
    }

    /** Remet le quota à son maximum ; appelée par la simulation à chaque intervalle. */
    public synchronized void resetActions() {
        actionsLeft = MAX_ACTIONS_PER_TURN;
    }

    private void checkQuota() throws NoActionLeftException {
        if (actionsLeft <= 0) {
            throw new NoActionLeftException();
        }
    }

    private void consumeAction() {
        actionsLeft--;
    }

    private static void requireNonNull(Object value, String what) {
        if (value == null) {
            throw new IllegalArgumentException("Le " + what + " ne peut pas être nul.");
        }
    }
}