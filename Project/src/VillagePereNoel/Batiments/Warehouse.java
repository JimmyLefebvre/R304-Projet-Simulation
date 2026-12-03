package VillagePereNoel.Batiments;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

import java.util.HashMap;

public class Warehouse extends Batiment {

    private HashMap<String, Integer> stock ;
    private int maxQuantityPerFood ;

    public Warehouse() {
        super() ;
        this.setName("Réserve") ;
        this.setSurface(100) ;
        this.setWelcomingCapacity(0) ;
        this.setPresentCharacters(new ArrayList<Character>()) ;
        this.stock = new HashMap<String, Integer>() ;
        this.maxQuantityPerFood = 50 ;
    }

    public HashMap<String, Integer> getStock() {
        return stock ;
    }
    public void setStock(HashMap<String, Integer> stock) {
        this.stock = stock ;
    }
    public int getMaxQuantityPerFood() {
        return maxQuantityPerFood ;
    }
    public void setMaxQuantityPerFood(int maxQuantityPerFood) {
        this.maxQuantityPerFood = maxQuantityPerFood ;
    }

    @Override
    public boolean welcome(Character character) {
        System.out.println("La réserve n'accueille aucun personnage") ;
        return false ;
    }

    @Override
    public void clean() {
        System.out.println("La réserve ne nécessite pas d'entretien") ;
    }

    public int addFood(String food, int quantity) {
        return 0 ;
    }

    public int removeFood(String food, int quantity) {
        return 0 ;
    }

    public int getQuantity(String food) {
        return 0 ;
    }

}
