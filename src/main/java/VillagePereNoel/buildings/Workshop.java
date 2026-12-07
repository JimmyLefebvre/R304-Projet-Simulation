package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class Workshop extends Building {

    public Workshop() {
        super();
        this.setName("Atelier de fabrication");
        this.setSurface(80);
        this.setWelcomingCapacity(12);
        this.setPresentCharacters(new ArrayList<Character>());
    }

    public boolean isAllowed(Character character) {
        return false;
    }

    @Override
    public boolean welcome(Character character) {
        if (this.isAllowed(character)) {
            return super.welcome(character) ;
        }
        return false; 
    }

    @Override
    public void performActivities() {
        applyActivity(1, -1);
    }

}
