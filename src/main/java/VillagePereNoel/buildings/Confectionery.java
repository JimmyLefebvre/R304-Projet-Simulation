package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class Confectionery extends Building {

    public Confectionery() {
        super("Confiserie", 50, 10);
    }

    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Humanoid;
    }

    @Override
    protected void onPresence(Character c) {
        c.increaseMagic(1);
        c.changeTiredness(-1);
    }
}