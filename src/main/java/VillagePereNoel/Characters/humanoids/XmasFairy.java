package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.MagicSchool;
import VillagePereNoel.buildings.Playground;
import VillagePereNoel.buildings.Workshop;

public final class XmasFairy extends Character implements Humanoid, Worker, FantasticBeing {

    private String sound = "Twinkle twinkle" ;
    private int timeWorked = 0 ;
    private final static int TIME_TO_COMPLETE_WORK = 5 ;

    public XmasFairy(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound;

    }

    @Override
    public void behaveFantastically() {

        if ((isIn(MagicSchool.class) || isIn(Playground.class)) && getTirednessStatus() >= 10) {
            
           this.gainMagicFromActivity();
           this.changeTiredness(-10); 

        } else {

            throw new IllegalStateException("Le bâtiment doit être une école de magie ou une aire de jeu.");

        }
    }

   @Override
    public void work() {
        
        if(isIn(Workshop.class)){

            if(!this.isWorking() && this.getTirednessStatus() >= 60){

                this.setWorking(true);
                this.changeTiredness(-60);
                this.gainMagicFromActivity();
            
            }

        }else{

            throw new IllegalStateException("Le bâtiment doit être un atelier ou le personnage travaille déjà");

        }

    }

    public void finishWork(){

        if(this.timeWorked == TIME_TO_COMPLETE_WORK){

            this.setWorking(false);

        }

    }

    public void progressWork() {

        if (this.isWorking()) {

            this.timeWorked++;

            if (this.timeWorked >= TIME_TO_COMPLETE_WORK) {

                this.setWorking(false);
                this.timeWorked = 0;
            }
        } else if (this.getTirednessStatus() >= 60) {
            
            this.setWorking(true);
            this.changeTiredness(-60);
            this.gainMagicFromActivity();
        }
    }

}
