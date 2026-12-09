package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.Characters.humanoids.Worker;
import VillagePereNoel.Characters.humanoids.XmasFairy;

public class Workshop extends Building {

    public Workshop() {
        super("Atelier de fabrication", 80, 12);
    }

    @Override
    public boolean isWorkplace() {
        return true;
    }

    @Override
    public boolean isAllowed(Character c) {
        return c instanceof Elf || c instanceof XmasFairy;
    }

    @Override
    protected void onPresence(Character c) {
        if (c instanceof Worker worker) {
            worker.work();
        }
    }
}