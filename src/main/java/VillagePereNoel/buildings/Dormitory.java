package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class Dormitory extends Building {

    private static final int REST_PER_TICK = 1;

    private Character.Gender occupantsGender;

    public Dormitory() {
        super("Chalet dortoir", 60, 8);
    }

    public Character.Gender getOccupantsGender() {
        return occupantsGender;
    }

    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Humanoid
                && (occupantsGender == null || c.getGender() == occupantsGender);
    }

    @Override
    protected void onArrival(Character c) {
        if (occupantsGender == null) {
            occupantsGender = c.getGender();
        }
        c.rest();
    }

    @Override
    protected void onDeparture(Character c) {
        c.wakeUp();
        if (getNbPresentCharacters() == 0) {
            occupantsGender = null;
        }
    }

    @Override
    protected void onPresence(Character c) {
        c.changeTiredness(REST_PER_TICK);
    }
}