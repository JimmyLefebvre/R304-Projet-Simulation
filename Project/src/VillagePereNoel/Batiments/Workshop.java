package VillagePereNoel.Batiments;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class Workshop extends Batiment {

    public Workshop() {
        super();
        this.setName("Atelier de fabrication");
        this.setSurface(80);
        this.setWelcomingCapacity(12);
        this.setNbPresentCharacters(0);
        this.setPresentCharacters(new ArrayList<Character>());
    }

    public boolean isAllowed(Character character) {
        return false;
    }

    @Override
    public boolean welcome(Character character) {
        return super.welcome(character);
    }

    public void performActivities() {

    }

}
