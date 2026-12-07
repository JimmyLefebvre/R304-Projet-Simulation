package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class MagicSchool extends Building {

    public MagicSchool() {
        super();
        this.setName("École de magie");
        this.setSurface(150);
        this.setWelcomingCapacity(20);
        this.setPresentCharacters(new ArrayList<Character>());
    }

    @Override
    public void performActivities() {
        applyActivity(1, -1);
    }

}
