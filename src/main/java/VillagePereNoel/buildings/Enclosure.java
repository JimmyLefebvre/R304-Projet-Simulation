package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.creatures.Creature;

public class Enclosure extends Building {

    private boolean open;
    private Class<? extends Creature> creatureType;

    public Enclosure() {
        this(false);
    }

    public Enclosure(boolean open) {
        super("Enclos", 200, 10);
        this.open = open;
    }

    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }

    public Class<? extends Creature> getCreatureType() { return creatureType; }
    public void setCreatureType(Class<? extends Creature> creatureType) { this.creatureType = creatureType; }

    @Override
    public boolean isAllowed(Character c) {
        return creatureType != null && creatureType.isInstance(c);
    }

    @Override
    protected void onPresence(Character c) {
        c.increaseMagic(1);
        c.changeTiredness(-1);
    }
}