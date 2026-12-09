package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;

public class Workshop extends Building {

    public Workshop() {
        super("Atelier de fabrication", 80, 12);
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