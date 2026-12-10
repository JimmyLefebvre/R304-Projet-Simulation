package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.*;
import VillagePereNoel.exceptions.*;

/**
 * Lutin humanoïde qui peut travailler, se divertir et pratiquer une activité fantastique.
 */
public sealed class Elf extends Character implements Humanoid, Worker, Entertainable, FantasticBeing permits MischiviousElf, PostalElf{

    private String sound = "Hihihihi" ;
    private final static int TIME_TO_COMPLETE_WORK = 5 ;
    private int timeWorked = 0 ;

    /**
     * Crée un lutin avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param genre genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public Elf(String name, Gender genre, int age) {
        super(name, genre, age);
    }

    @Override
    public String makeSound() {

       return this.sound ;
    }

    /**
     * Pratique une activité fantastique dans un lieu adapté lorsqu'il est assez reposé.
     *
     * @throws IllegalStateException si le lutin n'est pas dans une école de magie ou une aire de jeux,
     *         ou s'il est trop fatigué
     */
    @Override
    public void behaveFantastically() {

        if (!(isIn(MagicSchool.class) || isIn(Playground.class))) {
            
            throw new IllegalStateException("Le bâtiment doit être une école de magie ou une aire de jeu.");
        }
        if (this.getTirednessStatus() >= 10) {

            this.gainMagicFromActivity();
            this.changeTiredness(-10);
        }


    }

    /**
     * Se divertit dans une boutique de jouets ou une aire de jeux s'il a assez d'énergie.
     *
     * @throws IllegalStateException si le lieu ou le niveau de fatigue ne permet pas l'activité
     */
        
    @Override
    public void entertain() {

        if (!(this.isIn(ToyShop.class) || this.isIn(Playground.class))) {

           throw new IllegalStateException("Le bâtiment doit être une école de magie ou une aire de jeu.");

        }

        if (this.getTirednessStatus() >= 10) {
            
            this.gainMagicFromActivity();
            this.changeTiredness(-10);
        
        }
        

    }

    /**
     * Commence le travail dans l'atelier si le lutin ne travaille pas déjà et a assez d'énergie.
     *
     * @throws IllegalStateException si le lutin n'est pas dans un atelier
     */
    @Override
    public void work() {
        
        if(isIn(Workshop.class)){

            if(!this.isWorking() && this.getTirednessStatus() >= 60){

                this.setWorking(true);
                this.changeTiredness(-60);
                this.gainMagicFromActivity();
            
            }

        } else {

            throw new IllegalStateException("Le bâtiment doit être un atelier ou le personnage travaille déjà");

        }

    }

    /**
     * Termine le travail lorsque le temps requis est atteint.
     */
    public void finishWork(){

        if(this.timeWorked == TIME_TO_COMPLETE_WORK){

            this.setWorking(false);

        }

    }

    /**
     * Fait progresser le travail en cours ou le commence lorsque l'énergie suffisante est disponible.
     */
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

