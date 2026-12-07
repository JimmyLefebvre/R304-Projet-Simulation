package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class Enclosure extends Building {
    private boolean open ;
    private String creatureType ;

    public Enclosure() {
        this(false) ;
    }

    public Enclosure(boolean open) {
        super() ;
        this.setName("Enclos") ;
        this.setSurface(200) ;
        this.setWelcomingCapacity(10) ;
        this.setPresentCharacters(new ArrayList<Character>()) ;
        this.open = open ;
        this.creatureType = null ;
    }

    public boolean isOpen() {
        return open ;
    }

    public void setOpen(boolean open) {
        this.open = open ;
    }
    public String getCreatureType() {
        return creatureType ;
    }
    public void setCreatureType(String creatureType) {
        this.creatureType = creatureType ;
    }

    public boolean isAllowed(Character character) {
        if (character instanceof this.getCreatureType){
            return true;
        }
        return false ;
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
