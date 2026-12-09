package VillagePereNoel.buildings;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Food;
import VillagePereNoel.exceptions.BuildingNotCleanableException;

public class Warehouse extends Building {

    private final EnumMap<Food, Integer> stock = new EnumMap<>(Food.class);
    private int maxQuantityPerFood = 50;

    public Warehouse() {
        super("Réserve", 100, 0);
    }

    public Map<Food, Integer> getStock() {
        return Collections.unmodifiableMap(stock);
    }

    public int getMaxQuantityPerFood() { return maxQuantityPerFood; }
    public void setMaxQuantityPerFood(int maxQuantityPerFood) { this.maxQuantityPerFood = maxQuantityPerFood; }

    public int addFood(Food food, int quantity) {
        if (food == null || quantity <= 0) {
            return 0;
        }
        int current = getQuantity(food);
        int stored = Math.min(quantity, Math.max(0, maxQuantityPerFood - current));
        if (stored > 0) {
            stock.put(food, current + stored);
        }
        return stored;
    }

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

    public int getQuantity(Food food) {
        return stock.getOrDefault(food, 0);
    }

    public Optional<Food> pickAvailableFood() {
        return stock.keySet().stream().findFirst();
    }

    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    @Override
    protected void onPresence(Character c) {}

    @Override
    public void clean() throws BuildingNotCleanableException {
        throw new BuildingNotCleanableException("la réserve ne nécessite pas d'entretien");
    }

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