package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.creatures.Werewolf;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

class AccessRulesTest {

    private final Elf maleElf = new Elf("Jingle", Character.Gender.MALE, 120);
    private final Elf femaleElf = new Elf("Tinsel", Character.Gender.FEMALE, 90);
    private final Child child = new Child("Lea", Character.Gender.FEMALE, 8);
    private final Reindeer reindeer = new Reindeer("Rudolph", Character.Gender.MALE, 10);
    private final Werewolf wolf = new Werewolf("Fenrir", Character.Gender.MALE, 40);

    private static void assertRefused(Building b, Character c) {
        assertThrows(ForbiddenCharacterException.class, () -> b.welcome(c));
    }

    @Test
    void confectioneryAndToyShopOnlyTakeHumanoids() throws Exception {
        for (Building b : new Building[] { new Confectionery(), new ToyShop() }) {
            b.welcome(child);
            assertRefused(b, reindeer);
            assertEquals(1, b.getNbPresentCharacters());
        }
    }

    @Test
    void dormitoryRefusesEveryoneUntilGenderIsSet() {
        assertRefused(new Dormitory(), maleElf);
    }

    @Test
    void dormitoryKeepsToItsGender() throws Exception {
        Dormitory dorm = new Dormitory();
        dorm.setOccupantsGender(Character.Gender.MALE);
        dorm.welcome(maleElf);
        assertRefused(dorm, femaleElf);
        assertRefused(dorm, reindeer);
        assertEquals(1, dorm.getNbPresentCharacters());
    }

    @Test
    void enclosureRefusesEveryoneWithoutType() {
        assertRefused(new Enclosure(), reindeer);
    }

    @Test
    void enclosureOnlyTakesItsCreatureType() throws Exception {
        Enclosure pen = new Enclosure();
        pen.setCreatureType(Reindeer.class);
        pen.welcome(reindeer);
        assertRefused(pen, wolf);
        assertRefused(pen, maleElf);
        assertEquals(Reindeer.class, pen.getCreatureType());
    }

    @Test
    void enclosureIsClosedByDefault() {
        assertFalse(new Enclosure().isOpen());
        assertTrue(new Enclosure(true).isOpen());
        Enclosure pen = new Enclosure();
        pen.setOpen(true);
        assertTrue(pen.isOpen());
    }

    @Test
    void openToEveryoneBuildings() throws Exception {
        new MagicSchool().welcome(reindeer);
        new Playground().welcome(wolf);
    }

    @Test
    void workplacesRefuseEveryone() {
        assertRefused(new PostOffice(), maleElf);
        assertRefused(new Workshop(), maleElf);
    }
}