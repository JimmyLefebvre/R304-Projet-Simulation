package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Humanoid;

/**
 * Dortoir réservé aux humanoïdes d'un même genre pendant une occupation donnée.
 */
public class Dormitory extends Building {

    private static final int REST_PER_TICK = 1;

    private Character.Gender occupantsGender;

    /**
     * Crée un dortoir vide dont le genre d'occupation n'est pas encore fixé.
     */
    public Dormitory() {
        super("Chalet dortoir", 60, 8);
    }

    public Character.Gender getOccupantsGender() {
        return occupantsGender;
    }

    /**
     * N'accepte que les humanoïdes correspondant au genre déjà établi, le cas échéant.
     *
     * @param c personnage à vérifier
     * @return {@code true} si le personnage respecte ces conditions
     */
    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Humanoid
                && (occupantsGender == null || c.getGender() == occupantsGender);
    }

    /**
     * Fixe le genre de l'occupation à l'arrivée du premier occupant et le met au repos.
     *
     * @param c personnage arrivé
     */
    @Override
    protected void onArrival(Character c) {
        if (occupantsGender == null) {
            occupantsGender = c.getGender();
        }
        c.rest();
    }

    /**
     * Réveille le personnage et libère le genre lorsque le dortoir devient vide.
     *
     * @param c personnage parti
     */
    @Override
    protected void onDeparture(Character c) {
        c.wakeUp();
        if (getNbPresentCharacters() == 0) {
            occupantsGender = null;
        }
    }

    /**
     * Réduit la fatigue du personnage à chaque cycle de présence.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {
        c.changeTiredness(REST_PER_TICK);
    }
}