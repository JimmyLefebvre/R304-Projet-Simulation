package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class ToyShop extends Building {

    public ToyShop() {
        
        super() ;
        this.setName("Boutique de jouets") ;
        this.setSurface(60) ;
        this.setWelcomingCapacity(15) ;
        this.setPresentCharacters(new ArrayList<Character>()) ;
    }

    public boolean isAllowed(Character character) {
        if (character instanceof Humanoid){
            return true;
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
