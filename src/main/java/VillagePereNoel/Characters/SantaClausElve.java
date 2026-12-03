package VillagePereNoel.Characters;

public class SantaClausElve extends Character {

    public SantaClausElve(String name, Genre genre, int age) {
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

