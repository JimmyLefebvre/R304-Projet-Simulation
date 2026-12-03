package Projet.src.VillagePereNoel.Characters;

import Projet.src.VillagePereNoel.Food;
import Projet.src.VillagePereNoel.Batiments.Batiment;

public abstract class Character {

    protected enum Gender {Female, Male};

    private String name ;
    private Gender gender ;
    private int age ;
    private int tirednessStatus ;
    private boolean isResting ;
    private int hungerStatus ;
    private int xmasMagicStatus ;
    private Batiment position ;

    public Character (String name, Gender gender, int age){

        this.name = name ;
        this.gender = gender ;
        this.age = age ;
        this.isResting = false ;
        this.tirednessStatus = 100 ;
        this.hungerStatus = 100 ;
        this.xmasMagicStatus = 100 ; 

    } ;
    public abstract String makeSound() ;
    public void moveTo(Batiment destination){

        if (destination.welcome(this)) {

            this.position = destination ;
            
        }
        if (!destination.welcome(this)) {

            System.out.println("Le batiment est plein.");
            
        }
        else {

            System.out.println("Ce n'est pas une destination valide.");

        }

    } ;
    public void eat(Food food){

        if(this.getHungerStatus() < 100){

            this.setHungerStatus(this.getHungerStatus() + food.getNutritionalValue());
        }

    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Gender getGender() {
        return gender;
    }
    public void setGender(Gender gender) {
        this.gender = gender;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getTirednessStatus() {
        return tirednessStatus;
    }
    public void setTirednessStatus(int tirednessStatus) {
        this.tirednessStatus = tirednessStatus;
    }
    public boolean isResting() {
        return isResting;
    }
    public void setResting(boolean isResting) {
        this.isResting = isResting;
    }
    public int getHungerStatus() {
        return hungerStatus;
    }
    public void setHungerStatus(int hungerStatus) {
        this.hungerStatus = hungerStatus;
    }
    public int getXmasMagicStatus() {
        return xmasMagicStatus;
    }
    public void setXmasMagicStatus(int xmasMagicStatus) {
        this.xmasMagicStatus = xmasMagicStatus;
    }
    public Batiment getPosition() {
        return position;
    }
    public void setPosition(Batiment position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Character [name=" + name + ", gender=" + gender + ", age=" + age + ", tirednessStatus="
                + tirednessStatus + ", isResting=" + isResting + ", hungerStatus=" + hungerStatus + ", xmasMagicStatus="
                + xmasMagicStatus + ", position=" + position + "]";
    }
    
}
