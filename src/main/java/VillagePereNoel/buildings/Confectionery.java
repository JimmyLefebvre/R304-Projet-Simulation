package VillagePereNoel.buildings;

import java.util.ArrayList;
import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class Confectionery extends Building {
    
    public Confectionery() {
        super();
        this.setName("Confiserie") ;
        this.setSurface(50) ;
        this.setWelcomingCapacity(10) ;
        this.setPresentCharacters(new ArrayList<Character>()) ;
    }

    public boolean isAllowed(Character character) {
        if (character instanceof Humanoid) {
            return(true);
        }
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
