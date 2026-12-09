package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;

public class Playground extends Building {

    private boolean open = true;
    private int cleaningFrequency = 2;

    public Playground() {
        super("Aire de jeux", 300, 30);
    }

    public boolean isOpen() { return open; }
    public void setOpen(boolean open) { this.open = open; }
    public int getCleaningFrequency() { return cleaningFrequency; }
    public void setCleaningFrequency(int cleaningFrequency) { this.cleaningFrequency = cleaningFrequency; }

    @Override
    public boolean isAllowed(Character c) {
        return true;
    }

    @Override
    protected void onPresence(Character c) {
        c.increaseMagic(1);
        c.changeTiredness(-1);
    }
}