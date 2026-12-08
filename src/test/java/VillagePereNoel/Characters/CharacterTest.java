package VillagePereNoel.Characters;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character.Gender;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.Characters.humanoids.Humanoid;
import VillagePereNoel.Characters.humanoids.MischiviousElf;
import VillagePereNoel.buildings.Confectionery;
import VillagePereNoel.buildings.MagicSchool;

class CharacterTest {

    private Child child;

    @BeforeEach
    void setUp() {
        child = new Child("Lea", Character.Gender.FEMALE, 8);
    }

    @Test
    void toStringUsesClassNameAndName() {
        assertTrue(child.toString().contains("Lea"));
        assertTrue(child.toString().contains("Child"));
    }

    @Test
    void identitySettersUpdateState() {
        child.setName("Max");
        child.setGender(Character.Gender.MALE);
        child.setAge(9);
        assertEquals("Max", child.getName());
        assertEquals(Character.Gender.MALE, child.getGender());
        assertEquals(9, child.getAge());
    }

    @Test
    void statusSettersUpdateState() {
        child.setTirednessStatus(30);
        child.setXmasMagicStatus(70);
        assertEquals(30, child.getTirednessStatus());
        assertEquals(70, child.getXmasMagicStatus());
    }

    @Test
    void eatRaisesHunger() {
        child.setHungerStatus(50);
        child.eat(Food.OATMEAL);
        assertEquals(90, child.getHungerStatus());
    }

    @Test
    void eatIsCappedAt100() {
        child.setHungerStatus(90);
        child.eat(Food.OATMEAL);
        assertEquals(100, child.getHungerStatus());
    }

    @Test
    void eatWhenFullChangesNothing() {
        child.eat(Food.COOKIE);
        assertEquals(100, child.getHungerStatus());
    }

    @Test
    void everyFoodFeedsSomething() {
        for (Food f : Food.values()) {
            assertTrue(f.getNutritionalValue() > 0, f.name());
        }
    }

    @Test
    void moveToAcceptedBuildingSetsPosition() {
        MagicSchool school = new MagicSchool();
        child.moveTo(school);
        assertSame(school, child.getPosition());
        assertTrue(school.getPresentCharacters().contains(child));
    }

    @Test
    void moveToFullBuildingKeepsPosition() {
        MagicSchool school = new MagicSchool();
        school.setWelcomingCapacity(0);
        child.moveTo(school);
        assertNull(child.getPosition());
    }

    @Test
    void moveToForbiddenBuildingKeepsPosition() {
        Reindeer reindeer = new Reindeer("Rudolph", Character.Gender.MALE, 10);
        reindeer.moveTo(new Confectionery());
        assertNull(reindeer.getPosition());
    }

    @Test
    void humanoidsAndCreaturesStayApart() {
        Reindeer reindeer = new Reindeer("Rudolph", Character.Gender.MALE, 10);
        assertInstanceOf(Humanoid.class, child);
        assertInstanceOf(Creature.class, reindeer);
        assertFalse(Humanoid.class.isInstance(reindeer));
        assertFalse(Creature.class.isInstance(child));
    }

    @Test
    void mischievousElfIsAnElfAndAHumanoid() {
        MischiviousElf imp = new MischiviousElf("Pip", Character.Gender.MALE, 50);
        assertInstanceOf(Elf.class, imp);
        assertInstanceOf(Humanoid.class, imp);
    }

    private Character newCharacter() {
        return new Reindeer("Rudolph", Gender.MALE, 5);
    }

    @Test
    void magicStaysBetween0And100() {
        Character c = newCharacter();
        c.increaseMagic(500);
        assertEquals(100, c.getXmasMagicStatus());
        c.decreaseMagic(500);
        assertEquals(0, c.getXmasMagicStatus());
    }

    @Test
    void cannotEatWhileResting() {
        Character c = newCharacter();
        c.changeHunger(-50);
        c.rest();
        assertFalse(c.eat(Food.COOKIE));
    }

    @Test
    void eatingRaisesHungerGauge() {
        Character c = newCharacter();
        c.changeHunger(-50);
        assertTrue(c.eat(Food.COOKIE));
    }

    @Test
    void invalidConstructorArgumentsAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Reindeer(null, Gender.MALE, 5));
        assertThrows(IllegalArgumentException.class,
                () -> new Reindeer("X", Gender.MALE, -1));
    }
}
