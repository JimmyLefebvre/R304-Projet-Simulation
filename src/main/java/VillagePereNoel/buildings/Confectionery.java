package VillagePereNoel.buildings;

import java.util.ArrayList;
import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.*;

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

    public void performActivities() {
        for (int i = 0; i < this.getPresentCharacters().size(); ++i) {
            Character character = this.getPresentCharacters().get(i);
            character.setXmasMagicStatus(character.getXmasMagicStatus() + 1);
            character.setTirednessStatus(character.getTirednessStatus() - 1);
        }
    }
}
