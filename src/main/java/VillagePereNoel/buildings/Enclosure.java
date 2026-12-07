package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.creatures.Creature;

public class Enclosure extends Building {
    private boolean open ;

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
    public Class<? extends Creature> getCreatureType() {
        return creatureType;
    }

    public void setCreatureType(Class<? extends Creature> creatureType) {
        this.creatureType = creatureType;
    }

    private Class<? extends Creature> creatureType;

    public boolean isAllowed(Character c) {
    return creatureType != null && creatureType.isInstance(c);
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
