package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;

public class MagicSchool extends Building {

    public MagicSchool() {
        super("École de magie", 150, 20);
    }

    @Override
    public boolean isAllowed(Character c) {
        return c instanceof FantasticBeing;
    }

    @Override
    protected void onPresence(Character c) {
        if (c instanceof FantasticBeing being) {
            being.behaveFantastically();
        }
    }
}