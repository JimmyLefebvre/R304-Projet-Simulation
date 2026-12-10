package VillagePereNoel.Characters;

import VillagePereNoel.buildings.Building;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

/**
 * Base des personnages du village, avec leurs états de faim, fatigue et magie.
 */
public abstract class Character {

    /**
     * Genres possibles pour un personnage.
     */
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
    private boolean noisy ;

    /**
     * Crée un personnage avec ses valeurs initiales de faim, fatigue et magie.
     *
     * @param name nom non vide du personnage
     * @param gender genre du personnage
     * @param age âge non négatif du personnage
     * @throws IllegalArgumentException si le nom est vide, si le genre est absent ou si l'âge est négatif
     */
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


    /**
     * Produit une représentation contenant le nom et les principaux états du personnage.
     *
     * @return représentation textuelle du personnage
     */
    @Override
    public String toString() {
        return "Character [nom=" + name + ", niveau de fatigue=" + tirednessStatus + ", niveau de faim=" + hungerStatus
                + ", Magie de Noël=" + xmasMagicStatus + ", classe=" + getClass().getSimpleName() + "]";
    }

    /**
     * Déplace le personnage vers un bâtiment après validation de son accès et de la capacité.
     * Une destination nulle est ignorée sans modifier la position actuelle.
     *
     * @param destination bâtiment cible
     * @throws ForbiddenCharacterException si le bâtiment n'autorise pas ce personnage
     * @throws BuildingFullException si le bâtiment cible est plein
     */
    public void moveTo(Building destination)
        throws ForbiddenCharacterException, BuildingFullException {
        if (destination == null) {
            System.out.println("Ce n'est pas une destination valide.");
            return;
        }
        if (destination == position) {
            return;
        }
        if (!destination.isAllowed(this)) {
            throw new ForbiddenCharacterException(name);
        }
        if (destination.isFull()) {
            throw new BuildingFullException(destination.getName());
        }
        // L'ancienne présence n'est retirée qu'après la validation de la destination.
        if (position != null) {
            position.removeCharacter(this);
        }
        destination.welcome(this);
        position = destination;
    }

    /**
     * Augmente la magie gagnée lors d'une activité selon le gain standard.
     */
    public void gainMagicFromActivity(){

        this.increaseMagic(ACTIVITY_GAIN) ;

    }

    /**
     * Consomme un aliment si le personnage ne se repose pas et n'est pas déjà rassasié.
     *
     * @param food aliment consommé
     * @return {@code true} si l'aliment a été consommé
     * @throws NullPointerException si l'aliment est nul et que le personnage peut le consommer
     */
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

    /**
     * Vérifie si la position actuelle est une instance du type de bâtiment fourni.
     *
     * @param type type de bâtiment recherché
     * @return {@code true} si le personnage se trouve dans ce type de bâtiment
     */
    protected boolean isIn(Class<? extends Building> type) {

        if(this.getPosition() == null) {

            return false ;

        }

        return type.isInstance(this.getPosition());

    }

    /**
     * Met le personnage en état de repos.
     */
    public void rest() {

        this.isResting = true ;

    }

    /**
     * Termine l'état de repos du personnage.
     */
    public void wakeUp(){

        this.isResting = false ;

    }

    public boolean isWorking(){

        return working ;

    }

    /**
     * Modifie la fatigue en maintenant sa valeur entre les bornes autorisées.
     *
     * @param value variation appliquée à la fatigue
     */
    public void changeTiredness(int value) {
        this.tirednessStatus = Math.max(MIN_STAT, Math.min(MAX_STAT, this.tirednessStatus + value));
    }

    /**
     * Modifie la faim en maintenant sa valeur entre les bornes autorisées.
     *
     * @param value variation appliquée à la faim
     */
    public void changeHunger(int value) {
        this.hungerStatus = Math.max(MIN_STAT, Math.min(MAX_STAT, this.hungerStatus + value));
    }

    public String makeSound(){

        return this.sound;

    }

    /**
     * Augmente la magie de Noël sans dépasser sa valeur maximale.
     *
     * @param value quantité de magie à ajouter
     */
    public void increaseMagic(int value){

        if(this.xmasMagicStatus + value > MAX_STAT){
        
            this.xmasMagicStatus = MAX_STAT ;
        }
        else {

            this.xmasMagicStatus += value ;

        }

    }



    /**
     * Réduit la magie de Noël sans passer sous sa valeur minimale.
     *
     * @param value quantité de magie à retirer
     */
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
    public boolean isNoisy() { return noisy; }
    public void setNoisy(boolean noisy) { this.noisy = noisy; }
}