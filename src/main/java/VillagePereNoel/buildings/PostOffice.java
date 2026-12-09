package VillagePereNoel.buildings;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.humanoids.PostalElf;

public class PostOffice extends Building {

    public PostOffice() {
        super("Bureau de poste", 70, 6);
    }

    @Override
    public boolean isWorkplace() {
        return true;
    }

    @Override
    public boolean isAllowed(Character c) {
        return c instanceof PostalElf;
    }

    @Override
    protected void onPresence(Character c) {
        if (c instanceof PostalElf postalElf) {
            postalElf.work();
        }
    }
}