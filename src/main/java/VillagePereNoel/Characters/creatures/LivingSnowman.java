package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.Enclosure;
import VillagePereNoel.buildings.MagicSchool;
import VillagePereNoel.buildings.Playground;

/**
 * Personnage fantastique qui fond après plusieurs cycles passés à l'intérieur.
 */
public final class LivingSnowman extends Character implements Creature, FantasticBeing {

    private String sound = "Crcrcrcr" ;
    private final static int MAX_TICKS_INDOOR = 3 ;
    private int ticksIndoor = 0 ;

    /**
     * Crée un bonhomme de neige vivant avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public LivingSnowman(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

    /**
     * Exerce son activité fantastique dans une école de magie ou une aire de jeux s'il est assez reposé.
     *
     * @throws IllegalStateException si le lieu ou le niveau de fatigue ne permet pas l'activité
     */
    @Override
    public void behaveFantastically() {

        if (!(isIn(MagicSchool.class) || isIn(Playground.class))) {
            throw new IllegalStateException("Le bâtiment doit être une école de magie ou une aire de jeu.");
        }
        if (getTirednessStatus() >= 10) {
            
           this.gainMagicFromActivity();
           this.changeTiredness(-10); 

        }
    } 

    /**
     * Met à jour le nombre de cycles consécutifs passés à l'intérieur.
     *
     * @param indoors indique si le lieu courant est intérieur
     */
    public void updateIndoors(boolean indoors) {
        
        if (indoors) {

            this.ticksIndoor++;

        } else {

            this.ticksIndoor = 0;

        }
    }

    /**
     * Indique si le bonhomme de neige a atteint sa limite de cycles à l'intérieur.
     *
     * @return {@code true} après au moins trois cycles consécutifs à l'intérieur
     */
    public boolean hasMelted() {

        return ticksIndoor >= MAX_TICKS_INDOOR;
        
    }
}