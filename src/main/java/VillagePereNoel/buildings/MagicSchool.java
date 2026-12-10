package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;

/**
 * École réservée aux êtres fantastiques, qui y exercent leurs capacités.
 */
public class MagicSchool extends Building {

    /**
     * Crée l'école de magie.
     */
    public MagicSchool() {
        super("École de magie", 150, 20);
    }

    /**
     * N'autorise que les êtres fantastiques.
     *
     * @param c personnage à vérifier
     * @return {@code true} si le personnage est un être fantastique
     */
    @Override
    public boolean isAllowed(Character c) {
        return c instanceof FantasticBeing;
    }

    /**
     * Fait agir fantastiquement un occupant qui est un être fantastique.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {
        if (c instanceof FantasticBeing being) {
            being.behaveFantastically();
        }
    }
}