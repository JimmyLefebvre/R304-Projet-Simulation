package VillagePereNoel.buildings;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;

public class ClockTower extends Building {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
    private static ClockTower instance;

    private ClockTower() {
        super("Tour de l'horloge", 40, 0);
    }

    public static synchronized ClockTower getInstance() {
        if (instance == null) {
            instance = new ClockTower();
        }
        return instance;
    }

    public int getTotalMagic() {
        return CharactersList.getInstance().getValue().stream()
                .mapToInt(Character::getXmasMagicStatus)
                .sum();
    }

    public String getTime() {
        return LocalTime.now().format(TIME_FORMAT);
    }

    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    @Override
    protected void onPresence(Character c) {}

    @Override
    public void display() {
        System.out.println("Bâtiment : " + getName());
        System.out.println("  heure : " + getTime());
        System.out.println("  magie de Noël totale : " + getTotalMagic());
    }
}