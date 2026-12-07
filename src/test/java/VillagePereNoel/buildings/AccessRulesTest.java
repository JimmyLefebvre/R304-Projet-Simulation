package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.creatures.Werewolf;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.Characters.humanoids.Elf;

class AccessRulesTest {

    private final Elf maleElf = new Elf("Jingle", Character.Gender.MALE, 120);
    private final Elf femaleElf = new Elf("Tinsel", Character.Gender.FEMALE, 90);
    private final Child child = new Child("Lea", Character.Gender.FEMALE, 8);
    private final Reindeer reindeer = new Reindeer("Rudolph", Character.Gender.MALE, 10);
    private final Werewolf wolf = new Werewolf("Fenrir", Character.Gender.MALE, 40);

    @Test
    void confectioneryAndToyShopOnlyTakeHumanoids() {
        for (Building b : new Building[] { new Confectionery(), new ToyShop() }) {
            assertTrue(b.welcome(child));
            assertFalse(b.welcome(reindeer));
            assertEquals(1, b.getNbPresentCharacters());
        }
    }

    @Test
    void dormitoryRefusesEveryoneUntilGenderIsSet() {
        assertFalse(new Dormitory().welcome(maleElf));
    }

    @Test
    void dormitoryKeepsToItsGender() {
        Dormitory dorm = new Dormitory();
        dorm.setOccupantsGender(Character.Gender.MALE);
        assertTrue(dorm.welcome(maleElf));
        assertFalse(dorm.welcome(femaleElf));
        assertFalse(dorm.welcome(reindeer));
        assertEquals(1, dorm.getNbPresentCharacters());
    }

    @Test
    void enclosureRefusesEveryoneWithoutType() {
        assertFalse(new Enclosure().welcome(reindeer));
    }

    @Test
    void enclosureOnlyTakesItsCreatureType() {
        Enclosure pen = new Enclosure();
        pen.setCreatureType(Reindeer.class);
        assertTrue(pen.welcome(reindeer));
        assertFalse(pen.welcome(wolf));
        assertFalse(pen.welcome(maleElf));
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
}