package VillagePereNoel.Batiments;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;


public class PostOffice extends Batiment {

    public PostOffice() {
        super() ;
        this.setName("Bureau de poste");
        this.setSurface(70);
        this.setWelcomingCapacity(6);
        this.setPresentCharacters(new ArrayList<Character>());
    }

    public boolean isAllowed(Character character) {
        return false ;
    }

    @Override
    public boolean welcome(Character character) {
        return super.welcome(character) ;
    }

    public void performActivities() {
    }

}
