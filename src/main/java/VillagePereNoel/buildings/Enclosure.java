package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.Characters.humanoids.Humanoid;

public class Enclosure extends Building {

    private static final int REST_PER_TICK = 1;

    private boolean open;
    private Class<?> creatureType;

    public Enclosure() {
        this(false);
    }

    public Enclosure(boolean open) {
        super("Enclos", 200, 10);
        this.open = open;
    }

    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }
    public Class<?> getCreatureType() { return creatureType; }

    @Override
    public boolean isIndoor() {
        return !open;
    }

    @Override
    public boolean isAllowed(Character c) {
        if (c instanceof Humanoid) {
            return open;
        }
        if (c instanceof Creature) {
            return creatureType == null || creatureType == c.getClass();
        }
        return false;
    }

    @Override
    protected void onArrival(Character c) {
        if (c instanceof Creature && creatureType == null) {
            creatureType = c.getClass();
        }
        c.rest();
    }

    @Override
    protected void onDeparture(Character c) {
        c.wakeUp();
        if (getPresentCharacters().stream().noneMatch(x -> x instanceof Creature)) {
            creatureType = null;
        }
    }

    @Override
    protected void onPresence(Character c) {
        c.changeTiredness(REST_PER_TICK);
    }
}