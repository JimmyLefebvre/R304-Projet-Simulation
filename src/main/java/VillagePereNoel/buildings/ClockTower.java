package VillagePereNoel.buildings;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;

/**
 * Tour singleton qui expose l'heure et la magie de Noël totale du village.
 */
public class ClockTower extends Building {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
    private static ClockTower instance;

    /**
     * Crée la tour avec une capacité nulle, qui interdit l'accueil de personnages.
     */
    private ClockTower() {
        super("Tour de l'horloge", 40, 0);
    }

    /**
     * Retourne l'unique instance de la tour, créée à la première demande.
     *
     * @return l'instance partagée de la tour de l'horloge
     */
    public static synchronized ClockTower getInstance() {
        if (instance == null) {
            instance = new ClockTower();
        }
        return instance;
    }

    /**
     * Calcule la somme de la magie de Noël de tous les personnages du village.
     *
     * @return le total de magie de Noël
     */
    public int getTotalMagic() {
        return CharactersList.getInstance().getAll().stream()
                .mapToInt(Character::getXmasMagicStatus)
                .sum();
    }

    /**
     * Retourne l'heure courante au format heures et minutes.
     *
     * @return l'heure au format {@code HH:mm}
     */
    public String getTime() {
        return LocalTime.now().format(TIME_FORMAT);
    }

    /**
     * Refuse tous les personnages, la tour ayant une capacité nulle.
     *
     * @param c personnage à vérifier
     * @return toujours {@code false}
     */
    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    /**
     * N'applique aucun comportement de présence, car aucun personnage n'est accepté.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {}

    /**
     * Affiche l'heure et le total de magie au lieu des informations standard.
     */
    @Override
    public void display() {
        System.out.println("Bâtiment : " + getName());
        System.out.println("  heure : " + getTime());
        System.out.println("  magie de Noël totale : " + getTotalMagic());
    }
}