package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;

public class SantaClausHouse extends Building {

    private static SantaClausHouse instance;

    private SantaClausHouse() {
        super("Maison du Père Noël", 120, 0);
    }

    public static synchronized SantaClausHouse getInstance() {
        if (instance == null) {
            instance = new SantaClausHouse();
        }
        return instance;
    }

    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    @Override
    protected void onPresence(Character c) {}
}