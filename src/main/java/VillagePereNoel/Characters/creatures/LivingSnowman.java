package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.Enclosure;
import VillagePereNoel.buildings.MagicSchool;
import VillagePereNoel.buildings.Playground;

public final class LivingSnowman extends Character implements Creature, FantasticBeing {

    private String sound = "Crcrcrcr" ;
    private final static int MAX_TICKS_INDOOR = 3 ;
    private int ticksIndoor = 0 ;

    public LivingSnowman(String name, Gender gender, int age) { super(name, gender, age); }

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

    public void updateIndoors(boolean indoors) {
        
        if (indoors) {

            this.ticksIndoor++;

        } else {

            this.ticksIndoor = 0;

        }
    }

    public boolean hasMelted() {

        return ticksIndoor >= MAX_TICKS_INDOOR;
        
    }
}
