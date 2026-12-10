package VillagePereNoel.village;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.buildings.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.*;

class SantaVillageTest {

    private SantaVillage village;

    /** Bâtiment minimal pour tester les limites du village. */
    private static class TestBuilding extends Building {
        TestBuilding(String name, int surface) {
            super(name, surface, 1);
        }

        @Override
        public boolean isAllowed(Character c) {
            return true;
        }

        @Override
        public void onPresence(Character c) {
        }
    }

    @BeforeEach
    void freshVillage() {
        CharactersList.getInstance().clear();
        village = new SantaVillage(1000, 15);
    }

    private boolean hasBuildingOfType(Class<? extends Building> type) {
        return village.getBuildings().stream().anyMatch(type::isInstance);
    }

    // ---------- limites du village ----------

    @Test
    void addBuildingRefusesWhatExceedsTheMaximumArea() {
        SantaVillage small = new SantaVillage(100, 10);
        assertTrue(small.addBuilding(new TestBuilding("A", 60)));
        assertFalse(small.addBuilding(new TestBuilding("B", 60)));
        assertEquals(60, small.getCurrentArea());
        assertEquals(1, small.getBuildings().size());
    }

    @Test
    void addBuildingRefusesWhatExceedsTheMaximumCapacity() {
        SantaVillage small = new SantaVillage(1000, 2);
        assertTrue(small.addBuilding(new TestBuilding("A", 10)));
        assertTrue(small.addBuilding(new TestBuilding("B", 10)));
        assertFalse(small.addBuilding(new TestBuilding("C", 10)));
        assertEquals(2, small.getBuildings().size());
    }

    // ---------- village par défaut ----------

    @Test
    void defaultVillageContainsEveryKindOfBuilding() {
        village = SantaVillage.createDefault();

        assertEquals(13, village.getBuildings().size());
        assertTrue(hasBuildingOfType(Dormitory.class));
        assertTrue(hasBuildingOfType(Enclosure.class));
        assertTrue(hasBuildingOfType(Warehouse.class));
        assertTrue(hasBuildingOfType(Confectionery.class));
        assertTrue(hasBuildingOfType(Workshop.class));
        assertTrue(hasBuildingOfType(PostOffice.class));
        assertTrue(hasBuildingOfType(MagicSchool.class));
        assertTrue(hasBuildingOfType(ToyShop.class));
        assertTrue(hasBuildingOfType(Playground.class));
        assertTrue(hasBuildingOfType(ClockTower.class));
    }

    @Test
    void defaultVillageRespectsItsOwnLimits() {
        village = SantaVillage.createDefault();
        assertTrue(village.getCurrentArea() <= village.getMaxArea());
        assertTrue(village.getCurrentCapacity() <= village.getMaxCapacity());
    }

    @Test
    void everyCharacterIsInExactlyOneBuilding() {
        village = SantaVillage.createDefault();

        int occupants = 0;
        for (Building b : village.getBuildings()) {
            occupants += b.getNbPresentCharacters();
        }
        assertEquals(CharactersList.getInstance().size(), occupants);

        for (Character c : CharactersList.getInstance().getAll()) {
            assertNotNull(c.getPosition(), c.getName() + " n'est dans aucun bâtiment");
            assertTrue(c.getPosition().getPresentCharacters().contains(c));
        }
    }

    @Test
    void dormitoriesAreSingleGenderAndEnclosuresSingleSpecies() {
        village = SantaVillage.createDefault();

        for (Building b : village.getBuildings()) {
            if (b instanceof Dormitory) {
                long genders = b.getPresentCharacters().stream()
                        .map(Character::getGender).distinct().count();
                assertTrue(genders <= 1, b.getName() + " est mixte");
            }
            if (b instanceof Enclosure) {
                long species = b.getPresentCharacters().stream()
                        .map(Object::getClass).distinct().count();
                assertTrue(species <= 1, b.getName() + " mélange plusieurs espèces");
            }
        }
    }

    @Test
    void defaultVillageHasAtLeastOnePranksterAndPopulationIsStable() {
        village = SantaVillage.createDefault();
        assertFalse(CharactersList.getInstance()
                .filter(VillagePereNoel.Characters.humanoids.MischiviousElf.class).isEmpty());
        assertEquals(17, CharactersList.getInstance().size());
    }

    @Test
    void callingCreateDefaultTwiceDoesNotDuplicateAnything() {
        village = SantaVillage.createDefault();
        village = SantaVillage.createDefault();

        assertEquals(13, village.getBuildings().size());
        assertEquals(17, CharactersList.getInstance().size());
    }

    @Test
    void totalMagicIsTheSumOfEveryCharactersMagic() {
        village = SantaVillage.createDefault();

        int sum = 0;
        for (Character c : CharactersList.getInstance().getAll()) {
            sum += c.getXmasMagicStatus();
        }
        assertEquals(sum, village.getTotalMagic());
    }

    // ---------- événements aléatoires ----------

    @Test
    @Timeout(10)
    void randomEventsNeverCrashNorLoopForever() {
        village = SantaVillage.createDefault();

        for (int i = 0; i < 500; i++) {
            village.applyRandomEvent();
        }
        // Seuls les humanoïdes peuvent disparaître, dévorés lors de rencontres funèbres.
        assertEquals(6, CharactersList.getInstance().filter(Creature.class).size());
        for (Character c : CharactersList.getInstance().getAll()) {
            assertTrue(c.getPosition().getPresentCharacters().contains(c));
        }
    }

    @Test
    @Timeout(10)
    void randomEventsMakeSomeCharactersNoisy() {
        village = SantaVillage.createDefault();

        boolean someoneWasNoisy = false;
        for (int i = 0; i < 500 && !someoneWasNoisy; i++) {
            village.applyRandomEvent();
            someoneWasNoisy = CharactersList.getInstance().getAll().stream().anyMatch(Character::isNoisy);
        }
        assertTrue(someoneWasNoisy);
    }

    @Test
    @Timeout(10)
    void randomEventsEndUpTriggeringADeadlyEncounter() {
        village = SantaVillage.createDefault();

        for (int i = 0; i < 5000 && CharactersList.getInstance().size() == 17; i++) {
            village.applyRandomEvent();
        }
        assertTrue(CharactersList.getInstance().size() < 17);
    }
}