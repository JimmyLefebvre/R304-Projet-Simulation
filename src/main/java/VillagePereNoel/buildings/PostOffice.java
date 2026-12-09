package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;

public class PostOffice extends Building {

    public PostOffice() {
        super("Bureau de poste", 70, 6);
    }

    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    @Override
    protected void onPresence(Character c) {
        c.increaseMagic(1);
        c.changeTiredness(-1);
    }
}