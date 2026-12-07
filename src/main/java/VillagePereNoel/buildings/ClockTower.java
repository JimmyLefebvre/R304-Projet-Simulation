package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class ClockTower extends Building {

    private static ClockTower instance ;
    private int totalChristmasMagic ;

    private ClockTower() {
        super() ;
        this.setName("Tour de l'horloge") ;
        this.setSurface(40) ;
        this.setWelcomingCapacity(0) ;
        this.totalChristmasMagic = 0 ;
    }

    public static ClockTower getInstance() {
        if (instance == null) {
            instance = new ClockTower() ;
        }
        return instance ;
    }

    public int getTotalChristmasMagic() {
        return totalChristmasMagic ;
    }

    public void setTotalChristmasMagic(int totalChristmasMagic) {
        this.totalChristmasMagic = totalChristmasMagic ;
    }

    @Override
    public boolean welcome(Character character) {
        System.out.println("La tour de l'horloge n'accueille aucun personnage") ;
        return false ;
    }


    public int calculateTotalChristmasMagic(ArrayList<Building> batiments) {
        return totalChristmasMagic ;
    }

    public String getTime() {
        return null ;
    }

}
