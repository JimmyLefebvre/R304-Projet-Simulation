package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Entertainable;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class ToyShop extends Building {

    public ToyShop() {
        super("Boutique de jouets", 60, 15);
    }

    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Humanoid;
    }

    @Override
    protected void onPresence(Character c) {
        if (c instanceof Entertainable entertainable) {
            entertainable.entertain();
        }
    }
}