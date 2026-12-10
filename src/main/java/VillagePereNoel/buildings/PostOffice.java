package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.PostalElf;

/**
 * Lieu de travail où seuls les lutins postiers peuvent exercer leur métier.
 */
public class PostOffice extends Building {

    /**
     * Crée le bureau de poste.
     */
    public PostOffice() {
        super("Bureau de poste", 70, 6);
    }

    /**
     * Indique que le bureau de poste est un lieu de travail.
     *
     * @return toujours {@code true}
     */
    @Override
    public boolean isWorkplace() {
        return true;
    }

    /**
     * N'autorise que les lutins postiers.
     *
     * @param c personnage à vérifier
     * @return {@code true} si le personnage est un lutin postier
     */
    @Override
    public boolean isAllowed(Character c) {
        return c instanceof PostalElf;
    }

    /**
     * Fait travailler tout occupant lutin postier.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {
        if (c instanceof PostalElf postalElf) {
            postalElf.work();
        }
    }
}