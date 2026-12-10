package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.Characters.humanoids.Humanoid;

/**
 * Enclos à ciel ouvert ou fermé, qui regroupe des créatures d'un même type.
 */
public class Enclosure extends Building {

    private static final int REST_PER_TICK = 1;

    private boolean open;
    private Class<?> creatureType;

    /**
     * Crée un enclos fermé sans type de créature déterminé.
     */
    public Enclosure() {
        this(false);
    }

    /**
     * Crée un enclos dans l'état d'ouverture indiqué.
     *
     * @param open indique si l'enclos est ouvert
     */
    public Enclosure(boolean open) {
        super("Enclos", 200, 10);
        this.open = open;
    }

    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }
    public Class<?> getCreatureType() { return creatureType; }

    /**
     * Un enclos ouvert est extérieur; un enclos fermé est intérieur.
     *
     * @return {@code true} si l'enclos est fermé
     */
    @Override
    public boolean isIndoor() {
        return !open;
    }

    /**
     * Autorise les humanoïdes seulement lorsque l'enclos est ouvert et regroupe les créatures
     * d'une seule classe.
     *
     * @param c personnage à vérifier
     * @return {@code true} si le personnage est autorisé
     */
    @Override
    public boolean isAllowed(Character c) {
        if (c instanceof Humanoid) {
            return open;
        }
        if (c instanceof Creature) {
            return creatureType == null || creatureType == c.getClass();
        }
        return false;
    }

    /**
     * Fixe le type de créature au premier accueil et met tout nouvel arrivant au repos.
     *
     * @param c personnage arrivé
     */
    @Override
    protected void onArrival(Character c) {
        if (c instanceof Creature && creatureType == null) {
            creatureType = c.getClass();
        }
        c.rest();
    }

    /**
     * Réveille le personnage et libère le type lorsque plus aucune créature ne reste.
     *
     * @param c personnage parti
     */
    @Override
    protected void onDeparture(Character c) {
        c.wakeUp();
        if (getPresentCharacters().stream().noneMatch(x -> x instanceof Creature)) {
            creatureType = null;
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