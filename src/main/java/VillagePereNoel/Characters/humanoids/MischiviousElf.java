package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;


public final class MischiviousElf extends Elf{

    private enum prankTypes {} ;
    private String sound = "Gnahahahaha" ;

    public MischiviousElf(String name, Gender gender, int age) {

        super(name, gender, age);
       
    }

    @Override 

    public String makeSound(){

        return this.sound ;

    }
    
}
