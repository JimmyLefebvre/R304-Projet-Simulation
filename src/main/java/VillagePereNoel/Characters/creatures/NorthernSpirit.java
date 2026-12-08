package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.MagicSchool;
import VillagePereNoel.buildings.Playground;

public final class NorthernSpirit extends Character implements Creature, FantasticBeing {

    private String sound = "Woooooooshhhhh" ;

    public NorthernSpirit(String name, Gender gender, int age) { super(name, gender, age); }


    @Override 

    public String makeSound(){

        return this.sound ;

    }


    @Override
    public void behaveFantastically() {
        
        if ((this.getPosition().getClass() == MagicSchool.class || this.getPosition().getClass() == Playground.class) && this.getTirednessStatus() >= 10) {
            
           this.gainMagicFromActivity();
           this.changeTiredness(-10); 

        } else {

            throw new IllegalStateException("Le bâtiment doit être une école de magie ou une aire de jeu.");

        }
    }

}
