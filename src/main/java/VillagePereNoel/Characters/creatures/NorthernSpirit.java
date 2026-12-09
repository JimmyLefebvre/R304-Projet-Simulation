package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;
import VillagePereNoel.buildings.MagicSchool;
import VillagePereNoel.buildings.Playground;

/**
 * Esprit fantastique du nord capable d'accroître sa magie dans des lieux adaptés.
 */
public final class NorthernSpirit extends Character implements Creature, FantasticBeing {

    private String sound = "Woooooooshhhhh" ;

    /**
     * Crée un esprit du nord avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public NorthernSpirit(String name, Gender gender, int age) { super(name, gender, age); }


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
        
        if ((this.getPosition().getClass() == MagicSchool.class || this.getPosition().getClass() == Playground.class) && this.getTirednessStatus() >= 10) {
            
           this.gainMagicFromActivity();
           this.changeTiredness(-10); 

        } else {

            throw new IllegalStateException("Le bâtiment doit être une école de magie ou une aire de jeu.");

        }
    }

}
