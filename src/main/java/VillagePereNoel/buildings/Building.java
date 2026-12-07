package VillagePereNoel.buildings;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public abstract class Building {

    public enum Cleanliness { bad, correct, good }

    private String name;
    private int surface;
    private int welcomingCapacity;
    private Cleanliness cleanlinessLevel = Cleanliness.good;
    private ArrayList<Character> presentCharacters = new ArrayList<>();

    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSurface() {
        return surface;
    }

    public void setSurface(int surface) {
        this.surface = surface;
    }

    public int getWelcomingCapacity() {
        return welcomingCapacity;
    }

    public void setWelcomingCapacity(int welcomingCapacity) {
        this.welcomingCapacity = welcomingCapacity;
    }

    public Cleanliness getCleanlinessLevel() { 
        return cleanlinessLevel; 
    }

    public void setCleanlinessLevel(Cleanliness cleanlinessLevel) {
        this.cleanlinessLevel = cleanlinessLevel;
    }

    public int getNbPresentCharacters() { 
        return presentCharacters.size(); 
    }

    public ArrayList<Character> getPresentCharacters() {
        return presentCharacters;
    }

    public void setPresentCharacters(ArrayList<Character> presentCharacters) {
        this.presentCharacters = presentCharacters;
    }

    @Override
    public String toString() {
        return "Batiment [name=" + name + ", surface=" + surface + ", welcomingCapacity=" + welcomingCapacity
                + ", clealinessLevel=" + cleanlinessLevel + ", nbPresentCharacters=" + getNbPresentCharacters()
                + ", presentCharacters=" + presentCharacters + "]";
    }

    public boolean welcome(Character character) {
        if (presentCharacters.size() < welcomingCapacity) {
            presentCharacters.add(character);
            return true;
        }
        System.out.println("Le bâtiment a atteint sa capacité maximale d'accueil");
        return false;
    }

    protected void applyActivity(int magic, int tiredness) {
        for (Character c : presentCharacters) {
            c.setXmasMagicStatus(c.getXmasMagicStatus() + magic);
            c.setTirednessStatus(c.getTirednessStatus() + tiredness);
        }
    }

    public void performActivities() {}

    public void clean() {
        if (presentCharacters.isEmpty() && cleanlinessLevel == Cleanliness.bad) {
            cleanlinessLevel = Cleanliness.good;
        } else {
            System.out.println("Le batiment doit être vide et sale pour être entretenu");
        }
    }
}
