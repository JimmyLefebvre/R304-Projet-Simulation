package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.buildings.Playground;
import VillagePereNoel.buildings.ToyShop;

/**
 * Enfant humanoïde qui gagne davantage de magie grâce aux activités de loisir.
 */
public final class Child extends Character implements Humanoid, Entertainable {

    private String sound = "Hahahahaha" ;

    /**
     * Crée un enfant avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public Child(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

    /**
     * Accorde à l'enfant le double du gain de magie standard d'une activité.
     */
    @Override 

    public void gainMagicFromActivity(){

        this.increaseMagic(2*ACTIVITY_GAIN);

    }



    /**
     * Divertit l'enfant et lui fait gagner de la magie s'il a suffisamment d'énergie.
     */
    @Override
    public void entertain() {

        if (this.getTirednessStatus() >= 10) {

            this.gainMagicFromActivity();
            this.changeTiredness(-10);
        }
    }


}
