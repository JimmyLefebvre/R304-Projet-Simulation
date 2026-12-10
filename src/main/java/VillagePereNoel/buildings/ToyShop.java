package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Entertainable;
import VillagePereNoel.Characters.humanoids.Humanoid;

/**
 * Boutique où les humanoïdes peuvent entrer et les personnages concernés se divertir.
 */
public class ToyShop extends Building {

    /**
     * Crée la boutique de jouets.
     */
    public ToyShop() {
        super("Boutique de jouets", 60, 15);
    }

    /**
     * N'autorise que les humanoïdes.
     *
     * @param c personnage à vérifier
     * @return {@code true} si le personnage est un humanoïde
     */
    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Humanoid;
    }

    /**
     * Divertit l'occupant s'il implémente le comportement correspondant.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {
        if (c instanceof Entertainable entertainable) {
            entertainable.entertain();
        }
    }
}