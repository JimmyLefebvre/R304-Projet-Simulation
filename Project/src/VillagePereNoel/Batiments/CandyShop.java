package VillagePereNoel.Batiments;

import java.util.ArrayList;
import VillagePereNoel.Characters.Character;

public class CandyShop extends Batiment {
    public CandyShop() {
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
        if this.isAllowed(character){
            return super.welcome(character) ;
        }
        return false;
    }

    public void performActivities() {
        for (int i = 0; i<this.getNbPresentCharacters;++i){
            this.getPresentCharactersIndex(i).setXmasMagicStatus(i.getXmasMagicStatus+1)
            this.getPresentCharactersIndex(i).setTirednessStatus(i.getTirednessStatus-1)
        }
    }
}
