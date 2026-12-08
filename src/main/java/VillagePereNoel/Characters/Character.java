package VillagePereNoel.Characters;

import VillagePereNoel.buildings.Building;

public abstract class Character {

    public enum Gender { FEMALE, MALE }

    public final static int MIN_STAT = 0 ;
    public final static int MAX_STAT = 100 ;
    public final static int INITIAL_MAGIC = 50 ;
    public final static int ACTIVITY_GAIN = 5 ; 


    private String name;
    private Gender gender;
    private int age;
    private int tirednessStatus;
    private boolean isResting;
    private int hungerStatus;
    private int xmasMagicStatus;
    private Building position;
    private String sound ;
    private boolean working ;

    public Character(String name, Gender gender, int age) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        }
        if (gender == null) {
            throw new IllegalArgumentException("Le genre est obligatoire.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("L'âge ne peut pas être négatif.");
        }

        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hungerStatus = MAX_STAT;    
        this.tirednessStatus = MAX_STAT;  
        this.xmasMagicStatus = INITIAL_MAGIC; 
        this.isResting = false;
    }


    @Override
    public String toString() {
        return "Character [nom=" + name + ", niveau de fatigue=" + tirednessStatus + ", niveau de faim=" + hungerStatus
                + ", Magie de Noël=" + xmasMagicStatus + ", classe=" + getClass().getSimpleName() + "]";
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

    public void gainMagicFromActivity(){

        this.increaseMagic(ACTIVITY_GAIN) ;

    }

    public boolean eat(Food food) {

        if (!this.isResting() && this.hungerStatus != MAX_STAT) {

            if (food.getNutritionalValue() + this.getHungerStatus()  > MAX_STAT) {

                this.hungerStatus = MAX_STAT ; 

                return true ;

            }
            else {

                this.hungerStatus += food.getNutritionalValue() ;

                return true ;

            }
        
        } else {

            return false ;

        }
    }

    protected boolean isIn(Class<? extends Building> type) {

        if(this.getPosition() == null) {

            return false ;

        }

        return type.isInstance(this.getPosition());

    }

    public void rest() {

        this.isResting = true ;

    }

    public void wakeUp(){

        this.isResting = false ;

    }

    public boolean isWorking(){

        return working ;

    }

    public void changeTiredness(int value){

        if(this.tirednessStatus + value < MAX_STAT && this.tirednessStatus + value> MIN_STAT){

            this.tirednessStatus += value ;

        }

        if (this.tirednessStatus + value > MAX_STAT){

            this.tirednessStatus = MAX_STAT ;
        }

        if (this.tirednessStatus + value < MIN_STAT) {

            this.tirednessStatus = MIN_STAT ;
            
        }

    }

    public void changeHunger(int value){

        if(this.hungerStatus + value < MAX_STAT && this.hungerStatus + value> MIN_STAT){

            this.hungerStatus += value ;

        }

        if (this.hungerStatus + value > MAX_STAT){

            this.hungerStatus = MAX_STAT ;
        }

        if (this.hungerStatus + value < MIN_STAT) {

            this.hungerStatus = MIN_STAT ;
            
        }

    }

    public String makeSound(){

        return this.sound;

    }

    public void increaseMagic(int value){

        if(this.xmasMagicStatus + value > MAX_STAT){
        
            this.xmasMagicStatus = MAX_STAT ;
        }
        else {

            this.xmasMagicStatus += value ;

        }

    }



    public void decreaseMagic(int value){

        
        if(this.xmasMagicStatus - value < MIN_STAT){
        
            this.xmasMagicStatus = MIN_STAT ;
        }
        else {

            this.xmasMagicStatus -= value ;

        }

    }

    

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
    public boolean getWorking() {return this.working ;}
    public void setWorking(boolean status){this.working = status ;}
}