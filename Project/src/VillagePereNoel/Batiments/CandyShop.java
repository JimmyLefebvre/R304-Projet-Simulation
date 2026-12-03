package VillagePereNoel.Batiments;

import java.util.ArrayList;
import VillagePereNoel.Characters.Character;

public class CandyShop extends Batiment {
    public CandyShop() {
        super() ;
        this.setName("Confiserie") ;
        this.setSurface(50) ;
        this.setWelcomingCapacity(10) ;
        this.setPresentCharacters(new ArrayList<Character>()) ;
    }
}
