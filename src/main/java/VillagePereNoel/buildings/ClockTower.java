package VillagePereNoel.buildings;

import java.util.List;

import VillagePereNoel.Characters.Character;

public class ClockTower extends Building {

    private static ClockTower instance;
    private int totalChristmasMagic;

    private ClockTower() {
        super("Tour de l'horloge", 40, 0);
    }

    public static ClockTower getInstance() {
        if (instance == null) {
            instance = new ClockTower();
        }
        return instance;
    }

    public int getTotalChristmasMagic() { return totalChristmasMagic; }
    public void setTotalChristmasMagic(int totalChristmasMagic) { this.totalChristmasMagic = totalChristmasMagic; }

    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    @Override
    protected void onPresence(Character c) {}

    public int calculateTotalChristmasMagic(List<Building> buildings) {
        return totalChristmasMagic;
    }

    public String getTime() {
        return null;
    }
}