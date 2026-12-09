package VillagePereNoel.buildings;

import java.util.Objects;

import VillagePereNoel.Characters.Character;

public class Confectionery extends Building {

    private final Warehouse supply;

    public Confectionery(Warehouse supply) {
        super("Confiserie", 50, 10);
        this.supply = Objects.requireNonNull(supply, "supply");
    }

    @Override
    public boolean isAllowed(Character c) {
        return true;
    }

    @Override
    protected void onPresence(Character c) {
        if (c.isResting()) {
            return;
        }
        supply.pickAvailableFood().ifPresent(food -> {
            if (c.eat(food)) {
                supply.removeFood(food, 1);
            }
        });
    }
}