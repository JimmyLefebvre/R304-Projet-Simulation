package VillagePereNoel.Batiments;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class Shcool extends Batiment {

    public Shcool() {
        super();
        this.setName("École de magie");
        this.setSurface(150);
        this.setWelcomingCapacity(20);
        this.setPresentCharacters(new ArrayList<Character>());
    }

    public void performActivities() {
    }

}
