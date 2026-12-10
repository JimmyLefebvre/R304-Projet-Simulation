package VillagePereNoel.buildings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.creatures.LivingSnowman;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.creatures.Werewolf;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.Characters.humanoids.PostalElf;
import VillagePereNoel.Characters.humanoids.XmasFairy;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

/**
 * Vérifie les règles d'accès propres à chaque bâtiment du village.
 */
class AccessRulesTest {

    private final Elf maleElf = new Elf("Jingle", Character.Gender.MALE, 120);
    private final Elf femaleElf = new Elf("Tinsel", Character.Gender.FEMALE, 90);
    private final PostalElf postal = new PostalElf("Penny", Character.Gender.FEMALE, 60);
    private final XmasFairy fairy = new XmasFairy("Stella", Character.Gender.FEMALE, 200);
    private final Child child = new Child("Lea", Character.Gender.FEMALE, 8);
    private final Reindeer reindeer = new Reindeer("Rudolph", Character.Gender.MALE, 10);
    private final Reindeer reindeer2 = new Reindeer("Comet", Character.Gender.MALE, 6);
    private final Werewolf wolf = new Werewolf("Fenrir", Character.Gender.MALE, 40);
    private final LivingSnowman snowman = new LivingSnowman("Frosty", Character.Gender.MALE, 2);

    private static void assertRefused(Building b, Character c) {
        assertThrows(ForbiddenCharacterException.class, () -> b.welcome(c));
    }

    @Test
    void closedBuildingsRefuseEveryone() {
        for (Building b : new Building[] { ClockTower.getInstance(), SantaClausHouse.getInstance(), new Warehouse() }) {
            assertRefused(b, maleElf);
            assertRefused(b, reindeer);
        }
    }

    @Test
    void confectioneryTakesEveryone() throws Exception {
        Confectionery shop = new Confectionery(new Warehouse());
        shop.welcome(child);
        shop.welcome(reindeer);
        shop.welcome(wolf);
        assertEquals(3, shop.getNbPresentCharacters());
    }

    @Test
    void toyShopOnlyTakesHumanoids() throws Exception {
        ToyShop shop = new ToyShop();
        shop.welcome(child);
        assertRefused(shop, reindeer);
        assertEquals(1, shop.getNbPresentCharacters());
    }

    @Test
    void dormitoryKeepsToTheGenderOfItsFirstOccupant() throws Exception {
        Dormitory dorm = new Dormitory();
        assertNull(dorm.getOccupantsGender());
        dorm.welcome(maleElf);
        assertEquals(Character.Gender.MALE, dorm.getOccupantsGender());
        assertRefused(dorm, femaleElf);
        assertRefused(dorm, reindeer);
        assertEquals(1, dorm.getNbPresentCharacters());
    }

    @Test
    void enclosureTakesOneCreatureTypeAtATime() throws Exception {
        Enclosure pen = new Enclosure();
        pen.welcome(reindeer);
        assertEquals(Reindeer.class, pen.getCreatureType());
        assertRefused(pen, wolf);
        pen.welcome(reindeer2);
        assertEquals(2, pen.getNbPresentCharacters());
    }

    @Test
    void enclosureTakesHumanoidsOnlyWhenOpen() throws Exception {
        Enclosure closed = new Enclosure(false);
        assertRefused(closed, maleElf);
        assertTrue(closed.isIndoor());
        Enclosure open = new Enclosure(true);
        open.welcome(maleElf);
        assertFalse(open.isIndoor());
        assertNull(open.getCreatureType());
    }

    @Test
    void enclosureIsClosedByDefault() {
        assertFalse(new Enclosure().isOpen());
        assertTrue(new Enclosure(true).isOpen());
    }

    @Test
    void magicSchoolOnlyTakesFantasticBeings() throws Exception {
        MagicSchool school = new MagicSchool();
        school.welcome(maleElf);
        school.welcome(fairy);
        school.welcome(snowman);
        assertRefused(school, child);
        assertRefused(school, reindeer);
        assertRefused(school, wolf);
    }

    @Test
    void workshopOnlyTakesElvesAndFairies() throws Exception {
        Workshop workshop = new Workshop();
        assertTrue(workshop.isWorkplace());
        workshop.welcome(maleElf);
        workshop.welcome(fairy);
        assertRefused(workshop, child);
        assertRefused(workshop, reindeer);
    }

    @Test
    void postOfficeOnlyTakesPostalElves() throws Exception {
        PostOffice office = new PostOffice();
        assertTrue(office.isWorkplace());
        office.welcome(postal);
        assertRefused(office, maleElf);
        assertRefused(office, fairy);
    }

    @Test
    void playgroundTakesEveryoneOutdoors() throws Exception {
        Playground p = new Playground();
        assertFalse(p.isIndoor());
        p.welcome(child);
        p.welcome(wolf);
        p.welcome(reindeer);
        assertEquals(3, p.getNbPresentCharacters());
    }
}