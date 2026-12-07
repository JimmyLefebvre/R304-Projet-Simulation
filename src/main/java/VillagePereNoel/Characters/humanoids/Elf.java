package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;

public sealed class Elf extends Character implements Humanoid permits MischiviousElf{

    public Elf(String name, Gender genre, int age) {
        super(name, genre, age);
    }

    @Override
    public String toString() {
        return "SantaClausElve" + getName();
    }

    @Override
    public void makeSound(String sound) {
        System.out.println(sound);
    }
}

