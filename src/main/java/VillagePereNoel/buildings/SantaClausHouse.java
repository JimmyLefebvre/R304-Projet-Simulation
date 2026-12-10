package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;

/**
 * Maison singleton du Père Noël, qui n'accueille aucun personnage.
 */
public class SantaClausHouse extends Building {

    private static SantaClausHouse instance;

    /**
     * Crée la maison avec une capacité nulle.
     */
    private SantaClausHouse() {
        super("Maison du Père Noël", 120, 0);
    }

    /**
     * Retourne l'unique instance de la maison, créée à la première demande.
     *
     * @return l'instance partagée de la maison du Père Noël
     */
    public static synchronized SantaClausHouse getInstance() {
        if (instance == null) {
            instance = new SantaClausHouse();
        }
        return instance;
    }

    /**
     * Refuse tous les personnages, la maison ayant une capacité nulle.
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
}