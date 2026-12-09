package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;

public class MagicSchool extends Building {

    public MagicSchool() {
        super("École de magie", 150, 20);
    }

    @Override
    public boolean isAllowed(Character c) {
        return true;
    }

    @Override
    protected void onPresence(Character c) {
        c.increaseMagic(1);
        c.changeTiredness(-1);
    }
}