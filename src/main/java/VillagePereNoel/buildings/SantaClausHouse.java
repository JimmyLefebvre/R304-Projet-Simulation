package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;


public class SantaClausHouse extends Building {

    private static SantaClausHouse instance;

    private SantaClausHouse() {
        super();
        this.setName("Maison du Père Noël");
        this.setSurface(120);
        this.setWelcomingCapacity(0);
    }

    public static SantaClausHouse getInstance() {
        if (instance == null) {
            instance = new SantaClausHouse();
        }
        return instance;
    }

    @Override
    public boolean welcome(Character character) {
        System.out.println("La maison du Père Noël n'accueille aucun personnage");
        return false;
    }

}
