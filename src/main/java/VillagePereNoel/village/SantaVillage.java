package VillagePereNoel.village;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Character.Gender;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.Food;
import VillagePereNoel.Characters.creatures.LivingSnowman;
import VillagePereNoel.Characters.creatures.NorthernSpirit;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.creatures.Werewolf;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.Characters.humanoids.MischiviousElf;
import VillagePereNoel.Characters.humanoids.PostalElf;
import VillagePereNoel.Characters.humanoids.XmasFairy;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.buildings.ClockTower;
import VillagePereNoel.buildings.Confectionery;
import VillagePereNoel.buildings.Dormitory;
import VillagePereNoel.buildings.Enclosure;
import VillagePereNoel.buildings.MagicSchool;
import VillagePereNoel.buildings.Playground;
import VillagePereNoel.buildings.PostOffice;
import VillagePereNoel.buildings.SantaClausHouse;
import VillagePereNoel.buildings.ToyShop;
import VillagePereNoel.buildings.Warehouse;
import VillagePereNoel.buildings.Workshop;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;
import VillagePereNoel.exceptions.VillageExceptions;
import VillagePereNoel.utils.RandomUtils;

/**
 * Le village du Père Noël : ses bâtiments, ses limites et ses événements aléatoires.
 *
 * <p>La superficie totale des bâtiments ne peut pas dépasser {@code maxArea}, et leur
 * nombre ne peut pas dépasser {@code maxCapacity}.
 */
public class SantaVillage {

    private SantaClaus santa;
    private int maxArea;
    private int currentArea = 0;
    private int maxCapacity;
    private int currentCapacity = 0;
    private List<Building> buildings;
    private final DeadlyEncounters deadlyEncounters = new DeadlyEncounters();

    /**
     * Crée un village vide.
     *
     * @param maxArea     superficie totale maximale des bâtiments
     * @param maxCapacity nombre maximal de bâtiments
     */
    public SantaVillage(int maxArea, int maxCapacity) {

        this.santa = SantaClaus.getInstance();
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.buildings = new ArrayList<Building>();
    }

    public int getMaxArea() {
        return maxArea;
    }

    public void setMaxArea(int maxArea) {
        this.maxArea = maxArea;
    }

    public int getCurrentArea() {
        return currentArea;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public int getCurrentCapacity() {
        return currentCapacity;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public SantaClaus getSantaClaus() {
        return santa;
    }

    /**
     * Ajoute un bâtiment si les limites du village le permettent.
     *
     * @param building le bâtiment à ajouter
     * @return {@code true} si le bâtiment a été ajouté, {@code false} s'il dépasserait
     *         la superficie ou le nombre de bâtiments maximal
     */
    public boolean addBuilding(Building building) {

        if (building == null) {
            return false;
        }

        if (this.currentArea + building.getSurface() <= this.maxArea
                && this.currentCapacity + 1 <= this.maxCapacity) {

            this.buildings.add(building);
            this.currentArea += building.getSurface();
            this.currentCapacity += 1;

            return true;
        }

        return false;
    }

    public int getCharacterCount() {

        return CharactersList.getInstance().size();
    }

    public void displayCharacterCount() {

        System.out.println("Le nombre de personnages dans le village : "
                + CharactersList.getInstance().size() + ".");
    }

    public void displayAllCharacters() {

        StringBuilder output = new StringBuilder("Liste des personnages présents dans le village : \n");

        for (Character c : CharactersList.getInstance().getAll()) {

            output.append("-" + c.toString() + "\n");
        }

        System.out.println(output);
    }

    /** Renvoie la magie totale de tous les personnages, mesurée par la tour de l'horloge. */
    public int getTotalMagic() {

        return ClockTower.getInstance().getTotalMagic();
    }

    /** Tire au hasard, sans doublon, jusqu'à la moitié des personnages du village. */
    private List<Character> pickRandomCharacters() {

        List<Character> all = CharactersList.getInstance().getAll();
        int nbCharactersPicked = RandomUtils.between(0, all.size() / 2);

        List<Character> charactersPicked = new ArrayList<Character>();

        for (int i = 0; i < nbCharactersPicked; i++) {

            Character characterPicked = RandomUtils.pick(all);

            if (!charactersPicked.contains(characterPicked)) {

                charactersPicked.add(characterPicked);
            }
        }

        return charactersPicked;
    }

    private void starveRandomCharacters() {

        for (Character c : pickRandomCharacters()) {

            c.changeHunger(-20);
        }
    }

    private void tireRandomCharacters() {

        for (Character c : pickRandomCharacters()) {

            c.changeTiredness(-20);
        }
    }

    private void dirtyRandomBuildings() {

        int nbBuildingPicked = RandomUtils.between(0, buildings.size() / 4);

        List<Building> buildingsPicked = new ArrayList<Building>();

        for (int i = 0; i < nbBuildingPicked; i++) {

            Building buildingPicked = RandomUtils.pick(this.buildings);

            if (!buildingsPicked.contains(buildingPicked)) {

                buildingsPicked.add(buildingPicked);
            }
        }

        for (Building b : buildingsPicked) {

            b.dirty();
        }
    }

    /** Ajoute un aliment tiré au hasard dans une réserve du village, s'il y en a une. */
    private void refillWarehouse() {

        List<Warehouse> warehouses = new ArrayList<Warehouse>();

        for (Building b : buildings) {

            if (b instanceof Warehouse w) {

                warehouses.add(w);
            }
        }

        if (warehouses.isEmpty()) {

            return;
        }

        Food pickedFood = RandomUtils.pick(Arrays.asList(Food.values()));

        RandomUtils.pick(warehouses).addFood(pickedFood, 1);
    }

    /** Fait du bruit au hasard ; seuls les derniers personnages entendus restent bruyants. */
    private void triggerRandomSound() {

        for (Character c : CharactersList.getInstance().getAll()) {

            c.setNoisy(false);
        }

        for (Character c : pickRandomCharacters()) {

            c.setNoisy(true);
            System.out.println(c.getName() + " : " + c.makeSound());
        }
    }

    /** Un lutin farceur tiré au hasard joue une farce, s'il y en a un dans le village. */
    private void triggerPranks() {

        List<MischiviousElf> pranksters = CharactersList.getInstance().filter(MischiviousElf.class);

        if (pranksters.isEmpty()) {

            return;
        }

        RandomUtils.pick(pranksters).PlayPrank();
    }

    /** Tente une rencontre funèbre et l'annonce si un humanoïde a été dévoré. */
    private void triggerDeadlyEncounter() {

        deadlyEncounters.trigger(buildings)
                .ifPresent(encounter -> System.out.println(encounter.describe()));
    }

    /** Déclenche un événement aléatoire (ou aucun) dans le village. */
    public void applyRandomEvent() {

        int number = RandomUtils.between(0, 7);

        switch (number) {

            case 0:
                this.tireRandomCharacters();
                return;

            case 1:
                this.starveRandomCharacters();
                return;

            case 2:
                this.dirtyRandomBuildings();
                return;

            case 3:
                this.refillWarehouse();
                return;

            case 4:
                this.triggerRandomSound();
                return;

            case 5:
                this.triggerPranks();
                return;

            case 6:
                this.triggerDeadlyEncounter();
                return;

            default:
                return;
        }
    }

        /** Ajoute les bâtiments au village ; une limite dépassée est un bug de configuration. */
    private void register(Building... newBuildings) {
        for (Building b : newBuildings) {
            if (!addBuilding(b)) {
                throw new IllegalStateException(
                        "Le bâtiment " + b.getName() + " dépasse les limites du village.");
            }
        }
    }

    /** Enregistre le personnage dans la liste globale puis le fait entrer dans le bâtiment. */
    private void place(Character c, Building b)
            throws ForbiddenCharacterException, BuildingFullException {
        CharactersList.getInstance().add(c);
        c.moveTo(b);
    }

    /**
     * Construit le village par défaut : 13 bâtiments et 17 personnages.
     *
     * <p>La configuration est écrite en dur et valide : toute exception ici est donc
     * un bug de programmation, signalé par une {@link IllegalStateException}.
     *
     * @return le village prêt à être simulé
     */
    public static SantaVillage createDefault() {
        SantaVillage village = new SantaVillage(1600, 15);
        village.reset();

        try {
            // ----- bâtiments -----
            Warehouse warehouse = new Warehouse();
            Confectionery confectionery = new Confectionery(warehouse);
            Dormitory boysChalet = new Dormitory();
            Dormitory girlsChalet = new Dormitory();
            Enclosure reindeerEnclosure = new Enclosure(false);
            Enclosure wolfEnclosure = new Enclosure(true);
            Workshop workshop = new Workshop();
            PostOffice postOffice = new PostOffice();
            MagicSchool school = new MagicSchool();
            ToyShop toyShop = new ToyShop();
            Playground playground = new Playground();
            SantaClausHouse house = SantaClausHouse.getInstance();
            ClockTower tower = ClockTower.getInstance();

            village.register(warehouse, confectionery, boysChalet, girlsChalet,
                    reindeerEnclosure, wolfEnclosure, workshop, postOffice,
                    school, toyShop, playground, house, tower);

            // ----- personnages -----
            village.place(new Child("Buddy", Gender.MALE, 8), boysChalet);
            village.place(new Child("Pip", Gender.MALE, 7), boysChalet);
            village.place(new Child("Hermey", Gender.MALE, 9), boysChalet);

            village.place(new Child("Stella", Gender.FEMALE, 8), girlsChalet);
            village.place(new Child("Flora", Gender.FEMALE, 7), girlsChalet);
            village.place(new Child("Jingle", Gender.FEMALE, 9), girlsChalet);

            village.place(new MischiviousElf("Sparkle", Gender.FEMALE, 120), workshop);
            village.place(new PostalElf("Penny", Gender.FEMALE, 110), postOffice);
            village.place(new Elf("Tom", Gender.MALE, 130), toyShop);

            village.place(new Child("Lily", Gender.FEMALE, 6), playground);
            village.place(new LivingSnowman("Frosty", Gender.MALE, 3), playground);

            village.place(new XmasFairy("Aurora", Gender.FEMALE, 200), school);

            village.place(new Reindeer("Rudolph", Gender.MALE, 6), reindeerEnclosure);
            village.place(new Reindeer("Comet", Gender.MALE, 5), reindeerEnclosure);
            village.place(new Reindeer("Vixen", Gender.MALE, 7), reindeerEnclosure);

            village.place(new Werewolf("Fenrir", Gender.MALE, 70), wolfEnclosure);
            village.place(new Werewolf("Luna", Gender.FEMALE, 60), wolfEnclosure);

            return village;

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Le village par défaut est invalide : " + e.getMessage(), e);
        }
    }

    /**
     * Remet le village à zéro : plus de bâtiments, plus de personnages, et les
     * singletons (maison du Père Noël, tour de l'horloge, liste des personnages)
     * sont vidés pour ne rien garder d'une construction précédente.
     */
    private void reset() {
        for (Building b : List.of(SantaClausHouse.getInstance(), ClockTower.getInstance())) {
            for (Character c : new ArrayList<>(b.getPresentCharacters())) {
                b.removeCharacter(c);
            }
        }

        buildings.clear();
        currentArea = 0;
        currentCapacity = 0;
        CharactersList.getInstance().clear();

        SantaClaus.getInstance().resetActions();
    }
}
