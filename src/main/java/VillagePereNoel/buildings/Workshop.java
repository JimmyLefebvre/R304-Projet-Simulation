package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.Characters.humanoids.Worker;
import VillagePereNoel.Characters.humanoids.XmasFairy;

/**
 * Lieu de travail réservé aux lutins et aux fées de Noël, où les ouvriers travaillent.
 */
public class Workshop extends Building {

    /**
     * Crée l'atelier de fabrication.
     */
    public Workshop() {
        super("Atelier de fabrication", 80, 12);
    }

    /**
     * Indique que l'atelier est un lieu de travail.
     *
     * @return toujours {@code true}
     */
    @Override
    public boolean isWorkplace() {
        return true;
    }

    /**
     * N'autorise que les lutins et les fées de Noël.
     *
     * @param c personnage à vérifier
     * @return {@code true} si le personnage est autorisé
     */
    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Elf || c instanceof XmasFairy;
    }

    /**
     * Fait travailler l'occupant s'il est un ouvrier.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {
        if (c instanceof Worker worker) {
            worker.work();
        }
    }
}