package VillagePereNoel.buildings;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Food;
import VillagePereNoel.exceptions.BuildingNotCleanableException;

/**
 * Réserve de nourriture dont les stocks sont plafonnés pour chaque aliment.
 */
public class Warehouse extends Building {

    private final EnumMap<Food, Integer> stock = new EnumMap<>(Food.class);
    private int maxQuantityPerFood = 50;

    /**
     * Crée une réserve vide.
     */
    public Warehouse() {
        super("Réserve", 100, 0);
    }

    /**
     * Retourne une vue non modifiable du stock.
     *
     * @return aliments et quantités actuellement stockés
     */
    public Map<Food, Integer> getStock() {
        return Collections.unmodifiableMap(stock);
    }

    public int getMaxQuantityPerFood() { return maxQuantityPerFood; }
    public void setMaxQuantityPerFood(int maxQuantityPerFood) { this.maxQuantityPerFood = maxQuantityPerFood; }

    /**
     * Ajoute une quantité d'aliment dans la limite du stock maximal.
     *
     * @param food aliment à stocker
     * @param quantity quantité demandée
     * @return quantité effectivement ajoutée, ou zéro si la demande est invalide
     */
    public int addFood(Food food, int quantity) {
        if (food == null || quantity <= 0) {
            return 0;
        }
        int current = getQuantity(food);
        // La quantité restante est bornée à zéro si le plafond est inférieur au stock actuel.
        int stored = Math.min(quantity, Math.max(0, maxQuantityPerFood - current));
        if (stored > 0) {
            stock.put(food, current + stored);
        }
        return stored;
    }

    /**
     * Retire au plus la quantité actuellement disponible pour cet aliment.
     *
     * @param food aliment à retirer
     * @param quantity quantité demandée
     * @return quantité effectivement retirée, ou zéro si la demande est invalide
     */
    public int removeFood(Food food, int quantity) {
        if (food == null || quantity <= 0) {
            return 0;
        }
        int current = getQuantity(food);
        int removed = Math.min(quantity, current);
        if (removed == 0) {
            return 0;
        }
        if (removed == current) {
            stock.remove(food);
        } else {
            stock.put(food, current - removed);
        }
        return removed;
    }

    /**
     * Retourne la quantité actuellement stockée pour un aliment.
     *
     * @param food aliment recherché
     * @return quantité stockée, ou zéro si l'aliment est absent
     */
    public int getQuantity(Food food) {
        return stock.getOrDefault(food, 0);
    }

    /**
     * Retourne un aliment disponible, s'il en existe un.
     *
     * @return un aliment disponible, ou un résultat vide si le stock est vide
     */
    public Optional<Food> pickAvailableFood() {
        return stock.keySet().stream().findFirst();
    }

    /**
     * Refuse toute entrée dans la réserve, qui ne sert pas de lieu d'accueil.
     *
     * @param c personnage à vérifier
     * @return toujours {@code false}
     */
    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    /**
     * N'applique aucun comportement de présence dans la réserve.
     *
     * @param c personnage présent
     */
    @Override
    protected void onPresence(Character c) {}

    /**
     * La réserve ne nécessite pas de nettoyage.
     *
     * @throws BuildingNotCleanableException systématiquement, car la réserve ne se nettoie pas
     */
    @Override
    public void clean() throws BuildingNotCleanableException {
        throw new BuildingNotCleanableException("la réserve ne nécessite pas d'entretien");
    }

    /**
     * Affiche le stock de chaque aliment ou indique que la réserve est vide.
     */
    @Override
    public void display() {
        System.out.println("Bâtiment : " + getName());
        System.out.println("  stock (max " + maxQuantityPerFood + " par aliment) :");
        if (stock.isEmpty()) {
            System.out.println("    vide");
        } else {
            stock.forEach((food, qty) -> System.out.println("    " + food + " : " + qty));
        }
    }
}