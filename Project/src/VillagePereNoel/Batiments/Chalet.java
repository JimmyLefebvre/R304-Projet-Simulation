package VillagePereNoel.Batiments;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class Chalet extends Batiment {
    private String occupantsSex;

    public Chalet() {
        super();
        this.setName("Chalet dortoir");
        this.setSurface(60);
        this.setWelcomingCapacity(8);
        this.setPresentCharacters(new ArrayList<Character>());
        this.occupantsSex = null;
    }

    public String getOccupantsSex() {
        return occupantsSex;
    }
    public void setOccupantsSex(String occupantsSex) {
        this.occupantsSex = occupantsSex;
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
