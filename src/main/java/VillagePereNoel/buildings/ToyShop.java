package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class ToyShop extends Building {

    public ToyShop() {
        
        super() ;
        this.setName("Boutique de jouets") ;
        this.setSurface(60) ;
        this.setWelcomingCapacity(15) ;
        this.setNbPresentCharacters(0) ;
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
