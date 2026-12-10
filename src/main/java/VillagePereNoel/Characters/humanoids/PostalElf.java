package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.buildings.PostOffice;
import VillagePereNoel.buildings.Workshop;

/**
 * Lutin spécialisé dans le travail au bureau de poste.
 */
public final class PostalElf extends Elf {

    private String sound = "Votre courrier est là" ;

    /**
     * Crée un lutin postier avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public PostalElf(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

    /**
     * Commence le travail au bureau de poste si le lutin a assez d'énergie et ne travaille pas déjà.
     *
     * @throws IllegalStateException si le lutin n'est pas au bureau de poste
     */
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
