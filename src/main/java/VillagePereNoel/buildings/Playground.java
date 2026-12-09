package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.Characters.humanoids.Entertainable;

public class Playground extends Building {

    private boolean open = true;
    private int cleaningFrequency = 2;
    private int ticksSinceDirty;

    public Playground() {
        super("Aire de jeux", 300, 30);
    }

    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }
    public int getCleaningFrequency() { return cleaningFrequency; }
    public void setCleaningFrequency(int cleaningFrequency) { this.cleaningFrequency = cleaningFrequency; }

    @Override
    public boolean isIndoor() {
        return false;
    }

    @Override
    public boolean isAllowed(Character c) {
        return true;
    }

    @Override
    protected void onPresence(Character c) {
        if (c instanceof Entertainable entertainable) {
            entertainable.entertain();
        }
        if (c instanceof FantasticBeing being) {
            being.behaveFantastically();
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (cleaningFrequency <= 0) {
            return;
        }
        ticksSinceDirty++;
        if (ticksSinceDirty >= cleaningFrequency) {
            dirty();
            ticksSinceDirty = 0;
        }
    }
}