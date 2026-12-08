package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.utils.RandomUtils;

import java.util.List;
public final class MischiviousElf extends Elf{

    private enum prankType {MAGIC_MILK , SOCK_SOUP , ROLLED_TOILET_PAPER , GOOGLY_EYES , ZIPLINE} ;
    private String sound = "Gnahahahaha" ;

    public MischiviousElf(String name, Gender gender, int age) {

        super(name, gender, age);
       
    }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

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
