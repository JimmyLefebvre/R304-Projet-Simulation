package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.FantasticBeing;

public sealed class Elf extends Character implements Humanoid, Worker, Entertainable, FantasticBeing permits MischiviousElf, PostalElf{

    private String sound = "Hihihihi" ;

    public Elf(String name, Gender genre, int age) {
        super(name, genre, age);
    }

    @Override
    public String makeSound() {

       return this.sound ;
    }

    @Override
    public void behaveFantastically() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'behaveFantastically'");
    }

    @Override
    public void entertain() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entertain'");
    }

    @Override
    public void work() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'work'");
    }
}

