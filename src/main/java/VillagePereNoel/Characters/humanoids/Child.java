package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;

public final class Child extends Character implements Humanoid, Entertainable {

    private String sound = "Hahahahaha" ;

    public Child(String name, Gender gender, int age) { super(name, gender, age); }

    @Override 

    public String makeSound(){

        return this.sound ;

    }

    @Override
    public void entertain() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entertain'");
    }


}
