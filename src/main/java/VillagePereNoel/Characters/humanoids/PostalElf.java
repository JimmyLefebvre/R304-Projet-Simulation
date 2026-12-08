package VillagePereNoel.Characters.humanoids;

public final class PostalElf extends Elf {

    private String sound = "Votre courrier est là" ;

    public PostalElf(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }
}
