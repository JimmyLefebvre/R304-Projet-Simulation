package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;

/**
 * Créature du village représentant un lycanthrope.
 */
public final class Werewolf extends Character implements Creature {

    private String sound = "Aouuuuuuuh" ;

    /**
     * Crée un lycanthrope avec les caractéristiques communes d'un personnage.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public Werewolf(String name, Gender gender, int age) { super(name, gender, age); }

    @Override
    public String makeSound() {
        return this.sound;
    }
}
