package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class Playground extends Building {

    private boolean open;
    private int cleaningFrequency;

    public Playground() {
        
        super();
        this.setName("Aire de jeux");
        this.setSurface(300);
        this.setWelcomingCapacity(30);
        this.setPresentCharacters(new ArrayList<Character>());
        this.open = true;
        this.cleaningFrequency = 2;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }
    public int getCleaningFrequency() {
        return cleaningFrequency;
    }
    public void setCleaningFrequency(int cleaningFrequency) {
        this.cleaningFrequency = cleaningFrequency;
    }

    public void performActivities() {
        for (int i = 0; i<this.getNbPresentCharacters;++i){
            this.getPresentCharactersIndex(i).setXmasMagicStatus(i.getXmasMagicStatus+1)
            this.getPresentCharactersIndex(i).setTirednessStatus(i.getTirednessStatus-1)
        }
    }

}
