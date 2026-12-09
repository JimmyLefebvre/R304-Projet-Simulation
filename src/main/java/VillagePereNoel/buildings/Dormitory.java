package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class Dormitory extends Building {

    private Character.Gender occupantsGender;

    public Dormitory() {
        super("Chalet dortoir", 60, 8);
    }

    public Character.Gender getOccupantsGender() { return occupantsGender; }
    public void setOccupantsGender(Character.Gender g) { this.occupantsGender = g; }

    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Humanoid && c.getGender() == occupantsGender;
    }

    @Override
    protected void onPresence(Character c) {
        c.increaseMagic(1);
        c.changeTiredness(1);
    }
}