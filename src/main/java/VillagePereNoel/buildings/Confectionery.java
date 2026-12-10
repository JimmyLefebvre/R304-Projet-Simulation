package VillagePereNoel.buildings;

import java.util.Objects;

import VillagePereNoel.Characters.Character;

/**
 * Bâtiment où les personnages non reposés peuvent consommer les aliments disponibles.
 */
public class Confectionery extends Building {

    private final Warehouse supply;

    /**
     * Crée la confiserie reliée à la réserve fournie.
     *
     * @param supply réserve dont les aliments sont distribués
     * @throws NullPointerException si la réserve est {@code null}
     */
    public Confectionery(Warehouse supply) {
        super("Confiserie", 50, 10);
        this.supply = Objects.requireNonNull(supply, "supply");
    }

    /**
     * Autorise tous les personnages à entrer dans la confiserie.
     *
     * @param c personnage à vérifier
     * @return toujours {@code true}
     */
    @Override
    public boolean isAllowed(Character c) {
        return true;
    }

    /**
     * Propose un aliment disponible au personnage, sauf s'il est en train de se reposer.
     *
     * @param c personnage présent
     */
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