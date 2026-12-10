package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;

/**
 * Personnage animal du village qui peut être accueilli dans un enclos.
 */
public final class Reindeer extends Character implements Creature{

    private String sound = "Meuhhhhhhhh" ;

    /**
     * Crée un renne avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public Reindeer(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }
}
