package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.utils.RandomUtils;

import java.util.List;
/**
 * Lutin farceur qui choisit une farce et modifie la magie des personnages du village.
 */
public final class MischiviousElf extends Elf{

    /**
     * Farces disponibles pour le lutin farceur.
     */
    private enum prankType {MAGIC_MILK , SOCK_SOUP , ROLLED_TOILET_PAPER , GOOGLY_EYES , ZIPLINE} ;
    private String sound = "Gnahahahaha" ;

    /**
     * Crée un lutin farceur avec les caractéristiques communes d'un lutin.
     *
     * @param name nom du personnage
     * @param gender genre du personnage
     * @param age âge du personnage
     * @throws IllegalArgumentException si les caractéristiques sont invalides
     */
    public MischiviousElf(String name, Gender gender, int age) {

        super(name, gender, age);
       
    }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

    /**
     * Tire une farce, augmente la magie des humanoïdes qui ne travaillent pas et réduit celle des créatures.
     *
     * @return la farce choisie au hasard
     */
    public prankType PlayPrank(){

        List<Humanoid> humanoids = CharactersList.getInstance().filter(Humanoid.class);

        List<Creature> creatures = CharactersList.getInstance().filter(Creature.class);

        List<prankType> pranks = List.of(prankType.values());

        prankType prankPlayed =  RandomUtils.pick(pranks);

        for (Humanoid h : humanoids) {

            Character c = (Character) h ;
           
            if (!c.isWorking() ) {

                if(c.getClass() == Child.class){

                    c.increaseMagic(2*ACTIVITY_GAIN);

                } else {

                    c.increaseMagic(ACTIVITY_GAIN);

                }
                
            }
            
        }

        for (Creature cr : creatures) {

            Character c = (Character) cr ;

            c.decreaseMagic(ACTIVITY_GAIN);
            
        }

        return prankPlayed ;

    }
    
}
