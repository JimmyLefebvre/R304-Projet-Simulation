package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;

public final class Reindeer extends Character implements Creature{

    private String sound = "Meuhhhhhhhh" ;

    public Reindeer(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }
}
