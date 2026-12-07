package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class MagicSchool extends Building {

    public MagicSchool() {
        super();
        this.setName("École de magie");
        this.setSurface(150);
        this.setWelcomingCapacity(20);
        this.setPresentCharacters(new ArrayList<Character>());
    }

    public void performActivities() {
        for (int i = 0; i<this.getNbPresentCharacters;++i){
            this.getPresentCharactersIndex(i).setXmasMagicStatus(i.getXmasMagicStatus+1)
            this.getPresentCharactersIndex(i).setTirednessStatus(i.getTirednessStatus-1)
        }
    }

}
