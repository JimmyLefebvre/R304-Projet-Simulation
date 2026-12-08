package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.utils.RandomUtils;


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

    //public prankType PlayPrank(){

        //TODO


    //}
    
}
