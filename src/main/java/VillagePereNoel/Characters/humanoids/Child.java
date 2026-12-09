package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.buildings.Playground;
import VillagePereNoel.buildings.ToyShop;

public final class Child extends Character implements Humanoid, Entertainable {

    private String sound = "Hahahahaha" ;

    public Child(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

    @Override 

    public void gainMagicFromActivity(){

        this.increaseMagic(2*ACTIVITY_GAIN);

    }



    @Override
    public void entertain() {

        if (this.getTirednessStatus() >= 10) {

            this.gainMagicFromActivity();
            this.changeTiredness(-10);
        }
    }


}
