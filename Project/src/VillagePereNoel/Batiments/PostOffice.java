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
        if this.isAllowed(character){
            return super.welcome(character) ;
        }
        return false;

    public void performActivities() {
        for (int i = 0; i<this.getNbPresentCharacters;++i){
            this.getPresentCharactersIndex(i).setXmasMagicStatus(i.getXmasMagicStatus+1)
            this.getPresentCharactersIndex(i).setTirednessStatus(i.getTirednessStatus-1)
        }
    }

}
