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

/**
 * Représente un bâtiment qui accueille des personnages et gère leur présence.
 */
public abstract class Building {

    /**
     * États de propreté d'un bâtiment, ordonnés du meilleur au pire.
     */
    public enum Cleanliness {
        GOOD, CORRECT, BAD;

        /**
         * Dégrade l'état d'un niveau, sans dépasser l'état le plus sale.
         *
         * @return le nouvel état de propreté
         */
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

    /**
     * Crée un bâtiment avec sa capacité et une propreté initiale satisfaisante.
     *
     * @param name nom du bâtiment
     * @param surface surface du bâtiment
     * @param welcomingCapacity nombre maximal de personnages accueillis
     */
    protected Building(String name, int surface, int welcomingCapacity) {
        this.name = name;
        this.surface = surface;
        this.welcomingCapacity = welcomingCapacity;
        this.cleanlinessLevel = Cleanliness.GOOD;
        this.presentCharacters = new ArrayList<>();
    }

    /**
     * Indique si le personnage peut entrer dans ce bâtiment.
     *
     * @param character personnage à vérifier
     * @return {@code true} si le personnage est autorisé
     */
    public abstract boolean isAllowed(Character character);

    /**
     * Applique le comportement propre au bâtiment à un personnage présent.
     *
     * @param character personnage présent
     */
    protected abstract void onPresence(Character character);

    /**
     * Exécute le comportement associé à l'arrivée d'un personnage.
     *
     * @param character personnage arrivé
     */
    protected void onArrival(Character character) {}

    /**
     * Exécute le comportement associé au départ d'un personnage.
     *
     * @param character personnage parti
     */
    protected void onDeparture(Character character) {}

    /**
     * Indique si le bâtiment sert de lieu de travail.
     *
     * @return {@code true} si le bâtiment est un lieu de travail
     */
    public boolean isWorkplace() { return false; }

    /**
     * Indique si le bâtiment est un lieu intérieur.
     *
     * @return {@code true} si le bâtiment est intérieur
     */
    public boolean isIndoor() { return true; }

    /**
     * Vérifie d'abord l'autorisation du personnage, puis la capacité du bâtiment.
     * Le personnage est ajouté avant l'exécution du comportement d'arrivée.
     *
     * @param character personnage à accueillir
     * @throws ForbiddenCharacterException si le personnage n'est pas autorisé
     * @throws BuildingFullException si le bâtiment a atteint sa capacité
     */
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

    /**
     * Retire un personnage et exécute le comportement de départ s'il était présent.
     *
     * @param character personnage à retirer
     * @return {@code true} si le personnage a été retiré
     */
    public boolean removeCharacter(Character character) {
        boolean removed = presentCharacters.remove(character);
        if (removed) {
            onDeparture(character);
        }
        return removed;
    }

    /**
     * Nettoie le bâtiment s'il est vide et dans l'état le plus sale.
     *
     * @throws BuildingNotCleanableException si le bâtiment n'est pas vide ou n'est pas sale
     */
    public void clean() throws BuildingNotCleanableException {
        if (!presentCharacters.isEmpty()) {
            throw new BuildingNotCleanableException("il n'est pas vide");
        }
        if (cleanlinessLevel != Cleanliness.BAD) {
            throw new BuildingNotCleanableException("il n'est pas sale");
        }
        cleanlinessLevel = Cleanliness.GOOD;
    }

    /**
     * Dégrade la propreté d'un niveau, jusqu'à l'état le plus sale.
     */
    public void dirty() {
        cleanlinessLevel = cleanlinessLevel.worsen();
    }

    /**
     * Applique les comportements de présence, puis les mises à jour propres aux personnages.
     * Les enfants sont divertis après leur comportement de présence; les bonshommes de neige
     * sont ensuite mis à jour et retirés s'ils ont fondu.
     */
    public void tick() {
        Iterator<Character> it = presentCharacters.iterator();
        while (it.hasNext()) {
            Character c = it.next();
            onPresence(c);
            if (c instanceof Child child) {
                child.entertain();
            }
            if (c instanceof LivingSnowman snowman) {
                snowman.updateIndoors(isIndoor());
                if (snowman.hasMelted()) {
                    // L'itérateur retire l'occupant sans modifier directement la liste parcourue.
                    it.remove();
                    onDeparture(snowman);
                    CharactersList.getInstance().remove(snowman);
                }
            }
        }
    }

    /**
     * Affiche les informations du bâtiment et la liste de ses occupants.
     */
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

    /**
     * Produit une représentation compacte de l'occupation et de la propreté.
     *
     * @return le nom, l'occupation et l'état de propreté
     */
    @Override
    public String toString() {
        return name + " [" + presentCharacters.size() + "/" + welcomingCapacity + ", " + cleanlinessLevel + "]";
    }

    /**
     * Retourne une vue non modifiable des personnages présents.
     *
     * @return vue non modifiable des occupants
     */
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