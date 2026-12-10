package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.MagicSchool;
import VillagePereNoel.buildings.Playground;
import VillagePereNoel.buildings.Workshop;

/**
 * Fée humanoïde capable de travailler et d'effectuer des activités fantastiques.
 */
public final class XmasFairy extends Character implements Humanoid, Worker, FantasticBeing {

    private String sound = "Twinkle twinkle" ;
    private int timeWorked = 0 ;
    private final static int TIME_TO_COMPLETE_WORK = 5 ;

    /**
     * Crée une fée de Noël avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public XmasFairy(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound;

    }

    /**
     * Pratique une activité fantastique dans un lieu adapté lorsqu'elle est assez reposée.
     *
     * @throws IllegalStateException si le lieu ou le niveau de fatigue ne permet pas l'activité
     */
    @Override
    public void behaveFantastically() {
        if (!(this.isIn(MagicSchool.class) || this.isIn(Playground.class))) {
            throw new IllegalStateException("Le bâtiment doit être une école de magie ou une aire de jeu.");
        }
        if (this.getTirednessStatus() >= 10) {
            this.gainMagicFromActivity();
            this.changeTiredness(-10);
        }
    }

    /**
     * Commence le travail dans l'atelier si la fée ne travaille pas déjà et a assez d'énergie.
     *
     * @throws IllegalStateException si la fée n'est pas dans un atelier
     */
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
