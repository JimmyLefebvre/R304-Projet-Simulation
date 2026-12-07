package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class Dormitory extends Building {

    public Dormitory() {
        super();
        this.setName("Chalet dortoir");
        this.setSurface(60);
        this.setWelcomingCapacity(8);
        this.setPresentCharacters(new ArrayList<Character>());
        this.occupantsGender = null;
    }

    private Character.Gender occupantsGender;
    
    public Character.Gender getOccupantsGender() { 
        return occupantsGender; 
    }
    public void setOccupantsGender(Character.Gender g) { 
        this.occupantsGender = g; 
    }

    public boolean isAllowed(Character c) {
        return c instanceof Humanoid && c.getGender() == occupantsGender;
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
        applyActivity(1, 1);
    }

}
