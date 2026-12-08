package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;

public final class XmasFairy extends Character implements Humanoid, Worker, FantasticBeing {

    private String sound = "Twinkle twinkle" ;

    public XmasFairy(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound;

    }

    @Override
    public void behaveFantastically() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'behaveFantastically'");
    }

    @Override
    public void work() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'work'");
    }

}
