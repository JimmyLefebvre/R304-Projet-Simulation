package VillagePereNoel.buildings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.creatures.LivingSnowman;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.BuildingNotCleanableException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

public abstract class Building {

    public enum Cleanliness {
        GOOD, CORRECT, BAD;

        public Cleanliness worsen() {
            return switch (this) {
                case GOOD -> CORRECT;
                case CORRECT, BAD -> BAD;
            };
        }
    }

    private String name;
    private int surface;
    private int welcomingCapacity;
    private Cleanliness cleanlinessLevel;
    private final List<Character> presentCharacters;

    protected Building(String name, int surface, int welcomingCapacity) {
        this.name = name;
        this.surface = surface;
        this.welcomingCapacity = welcomingCapacity;
        this.cleanlinessLevel = Cleanliness.GOOD;
        this.presentCharacters = new ArrayList<>();
    }

    public abstract boolean isAllowed(Character character);

    protected abstract void onPresence(Character character);

    protected void onArrival(Character character) {}

    protected void onDeparture(Character character) {}

    public boolean isWorkplace() { return false; }

    public boolean isIndoor() { return true; }

    public final void welcome(Character character)
            throws ForbiddenCharacterException, BuildingFullException {
        if (!isAllowed(character)) {
            throw new ForbiddenCharacterException(character.getName());
        }
        if (isFull()) {
            throw new BuildingFullException(name);
        }
        presentCharacters.add(character);
        onArrival(character);
    }

    public boolean removeCharacter(Character character) {
        boolean removed = presentCharacters.remove(character);
        if (removed) {
            onDeparture(character);
        }
        return removed;
    }

    public void clean() throws BuildingNotCleanableException {
        if (!presentCharacters.isEmpty()) {
            throw new BuildingNotCleanableException("il n'est pas vide");
        }
        if (cleanlinessLevel != Cleanliness.BAD) {
            throw new BuildingNotCleanableException("il n'est pas sale");
        }
        cleanlinessLevel = Cleanliness.GOOD;
    }

    public void dirty() {
        cleanlinessLevel = cleanlinessLevel.worsen();
    }

    public void tick() {
        Iterator<Character> it = presentCharacters.iterator();
        while (it.hasNext()) {
            Character c = it.next();
            onPresence(c);
            if (c instanceof Child child) {
                child.entertain();
            }
            // TODO(Léna) : réactiver quand LivingSnowman expose updateIndoors(boolean) et hasMelted()
            // if (c instanceof LivingSnowman snowman) {
            //     snowman.updateIndoors(isIndoor());
            //     if (snowman.hasMelted()) {
            //         it.remove();
            //         onDeparture(snowman);
            //         CharactersList.getInstance().remove(snowman);
            //     }
            // }
        }
    }

    public void display() {
        System.out.println("Bâtiment : " + name);
        System.out.println("  surface : " + surface);
        System.out.println("  capacité : " + welcomingCapacity);
        System.out.println("  propreté : " + cleanlinessLevel);
        System.out.println("  occupants (" + presentCharacters.size() + ") :");
        for (Character c : presentCharacters) {
            System.out.println("    " + c);
        }
    }

    @Override
    public String toString() {
        return name + " [" + presentCharacters.size() + "/" + welcomingCapacity + ", " + cleanlinessLevel + "]";
    }

    public List<Character> getPresentCharacters() {
        return Collections.unmodifiableList(presentCharacters);
    }

    public int getNbPresentCharacters() { return presentCharacters.size(); }

    public boolean isFull() { return presentCharacters.size() >= welcomingCapacity; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getSurface() { return surface; }
    public void setSurface(int surface) { this.surface = surface; }
    public int getWelcomingCapacity() { return welcomingCapacity; }
    public void setWelcomingCapacity(int welcomingCapacity) { this.welcomingCapacity = welcomingCapacity; }
    public Cleanliness getCleanlinessLevel() { return cleanlinessLevel; }
    public void setCleanlinessLevel(Cleanliness level) { this.cleanlinessLevel = level; }
}