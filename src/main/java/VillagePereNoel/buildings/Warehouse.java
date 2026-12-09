package VillagePereNoel.buildings;

import java.util.HashMap;

import VillagePereNoel.Characters.Character;

public class Warehouse extends Building {

    private HashMap<String, Integer> stock = new HashMap<>();
    private int maxQuantityPerFood = 50;

    public Warehouse() {
        super("Réserve", 100, 0);
    }

    public HashMap<String, Integer> getStock() { return stock; }
    public void setStock(HashMap<String, Integer> stock) { this.stock = stock; }
    public int getMaxQuantityPerFood() { return maxQuantityPerFood; }
    public void setMaxQuantityPerFood(int maxQuantityPerFood) { this.maxQuantityPerFood = maxQuantityPerFood; }

    @Override
    public boolean isAllowed(Character c) {
        return false;
    }

    @Override
    protected void onPresence(Character c) {}

    public int addFood(String food, int quantity) { return 0; }
    public int removeFood(String food, int quantity) { return 0; }
    public int getQuantity(String food) { return 0; }
}