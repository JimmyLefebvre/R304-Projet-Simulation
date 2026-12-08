package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.buildings.PostOffice;
import VillagePereNoel.buildings.Workshop;

public final class PostalElf extends Elf {

    private String sound = "Votre courrier est là" ;

    public PostalElf(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

    @Override 

    public void work(){

        if(isIn(PostOffice.class)){

            if(!this.isWorking() && this.getTirednessStatus() >= 60){

                this.setWorking(true);
                this.changeTiredness(-60);
                this.gainMagicFromActivity();
            
            }

        }else{

            throw new IllegalStateException("Le bâtiment doit être un bureau de poste ou le personnage travaille déjà");

        }
    }
}
