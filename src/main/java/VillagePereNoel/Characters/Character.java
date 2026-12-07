package VillagePereNoel.Characters;

import VillagePereNoel.buildings.Building;

public abstract class Character {

    public enum Gender { FEMALE, MALE }

    private String name;
    private Gender gender;
    private int age;
    private int tirednessStatus;
    private boolean isResting;
    private int hungerStatus;
    private int xmasMagicStatus;
    private Building position;

    public Character(String name, Gender gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.isResting = false;
        this.tirednessStatus = 100;
        this.hungerStatus = 100;
        this.xmasMagicStatus = 100;
        
    }

    public void moveTo(Building destination) {
        if (destination == null) {
            System.out.println("Ce n'est pas une destination valide.");
            return;
        }
        if (destination.welcome(this)) {
            this.position = destination;
        } else {
            System.out.println("Le batiment est plein.");
        }
    }

    public void eat(Food food) {
        if (this.hungerStatus < 100) {
            this.hungerStatus = Math.min(100, this.hungerStatus + food.getNutritionalValue());
        }
    }

    public void makeSound(String sound) {
        System.out.println(sound); 
    }

    @Override
    public String toString() { return getClass().getSimpleName() + " " + name; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getTirednessStatus() { return tirednessStatus; }
    public void setTirednessStatus(int tirednessStatus) { this.tirednessStatus = tirednessStatus; }
    public boolean isResting() { return isResting; }
    public void setResting(boolean isResting) { this.isResting = isResting; }
    public int getHungerStatus() { return hungerStatus; }
    public void setHungerStatus(int hungerStatus) { this.hungerStatus = hungerStatus; }
    public int getXmasMagicStatus() { return xmasMagicStatus; }
    public void setXmasMagicStatus(int xmasMagicStatus) { this.xmasMagicStatus = xmasMagicStatus; }
    public Building getPosition() { return position; }
    public void setPosition(Building position) { this.position = position; }
}