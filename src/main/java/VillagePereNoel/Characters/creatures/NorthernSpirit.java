package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;

public final class NorthernSpirit extends Character implements Creature, FantasticBeing {

    private String sound = "Woooooooshhhhh" ;

    public NorthernSpirit(String name, Gender gender, int age) { super(name, gender, age); }


    @Override 

    public String makeSound(){

        return this.sound ;

    }


    @Override
    public void behaveFantastically() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'behaveFantastically'");
    }

}
