package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.Characters.humanoids.Entertainable;

/**
 * Aire de jeux extérieure qui divertit les occupants et se salit périodiquement.
 */
public class Playground extends Building {

    private boolean open = true;
    private int cleaningFrequency = 2;
    private int ticksSinceDirty;

    /**
     * Crée une aire de jeux ouverte avec son cycle de salissure initial.
     */
    public Playground() {
        super("Aire de jeux", 300, 30);
    }

    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }
    public int getCleaningFrequency() { return cleaningFrequency; }
    public void setCleaningFrequency(int cleaningFrequency) { this.cleaningFrequency = cleaningFrequency; }

    /**
     * Indique que l'aire de jeux est un espace extérieur.
     *
     * @return toujours {@code false}
     */
    @Override
    public boolean isIndoor() {
        return false;
    }

    @Override
    public boolean isAllowed(Character c) {
        return true;
    }

    /**
     * L'aire divertit les personnages concernés et fait agir les êtres fantastiques.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {
        if (c instanceof Entertainable entertainable) {
            entertainable.entertain();
        }
        if (c instanceof FantasticBeing being) {
            being.behaveFantastically();
        }
    }

    /**
     * Exécute d'abord le cycle du bâtiment, puis salit l'aire selon sa fréquence positive.
     */
    @Override
    public void tick() {
        super.tick();
        // Une fréquence nulle ou négative désactive la salissure périodique.
        if (cleaningFrequency <= 0) {
            return;
        }
        ticksSinceDirty++;
        if (ticksSinceDirty >= cleaningFrequency) {
            dirty();
            ticksSinceDirty = 0;
        }
    }
}