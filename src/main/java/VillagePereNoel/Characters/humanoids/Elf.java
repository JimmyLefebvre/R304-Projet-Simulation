package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.*;
import VillagePereNoel.exceptions.*;

public sealed class Elf extends Character implements Humanoid, Worker, Entertainable, FantasticBeing permits MischiviousElf, PostalElf{

    private String sound = "Hihihihi" ;
    private final static int TIME_TO_COMPLETE_WORK = 5 ;
    private int timeWorked = 0 ;

    public Elf(String name, Gender genre, int age) {
        super(name, genre, age);
    }

    @Override
    public String makeSound() {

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

    @Override
    public void entertain() {
        
        
        if ((this.getPosition().getClass() == ToyShop.class || this.getPosition().getClass() == Playground.class) && this.getTirednessStatus() >= 10 ) {
            
           this.gainMagicFromActivity();
           this.changeTiredness(-10); 

        } else {

            throw new IllegalStateException("Le bâtiment doit être une boutique de jouet ou une aire de jeu.");

        }

    }

    @Override
    public void work() {
        
        if(this.getPosition().getClass() == Workshop.class){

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
}

