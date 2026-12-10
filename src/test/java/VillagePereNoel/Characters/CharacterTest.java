package VillagePereNoel.Characters;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;
import VillagePereNoel.Characters.Character.Gender;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.Characters.creatures.LivingSnowman;
import VillagePereNoel.Characters.creatures.NorthernSpirit;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.Characters.humanoids.Entertainable;
import VillagePereNoel.Characters.humanoids.Humanoid;
import VillagePereNoel.Characters.humanoids.MischiviousElf;
import VillagePereNoel.Characters.humanoids.PostalElf;
import VillagePereNoel.Characters.humanoids.Worker;
import VillagePereNoel.Characters.humanoids.XmasFairy;
import VillagePereNoel.buildings.Playground;
import VillagePereNoel.buildings.ToyShop;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;

/**
 * Vérifie les états, déplacements, besoins et types des personnages.
 */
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
    void moveToAcceptedBuildingSetsPosition() throws Exception {
        Playground playground = new Playground();
        child.moveTo(playground);
        assertSame(playground, child.getPosition());
        assertTrue(playground.getPresentCharacters().contains(child));
    }

    @Test
    void moveToFullBuildingKeepsPosition() {
        Playground playground = new Playground();
        playground.setWelcomingCapacity(0);
        assertThrows(BuildingFullException.class, () -> child.moveTo(playground));
        assertNull(child.getPosition());
    }

    @Test
    void moveToForbiddenBuildingKeepsPosition() {
        Reindeer reindeer = new Reindeer("Rudolph", Character.Gender.MALE, 10);
        assertThrows(ForbiddenCharacterException.class, () -> reindeer.moveTo(new ToyShop()));
        assertNull(reindeer.getPosition());
    }

    @Test
    void moveToLeavesThePreviousBuilding() throws Exception {
        Playground playground = new Playground();
        ToyShop shop = new ToyShop();
        child.moveTo(playground);
        child.moveTo(shop);
        assertEquals(0, playground.getNbPresentCharacters());
        assertEquals(1, shop.getNbPresentCharacters());
        assertSame(shop, child.getPosition());
    }

    @Test
    void moveToSameBuildingDoesNotDuplicate() throws Exception {
        Playground playground = new Playground();
        child.moveTo(playground);
        child.moveTo(playground);
        assertEquals(1, playground.getNbPresentCharacters());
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

        private static List<Character> allCharacters() {
        return List.of(
                new Elf("Buddy", Gender.MALE, 120),
                new MischiviousElf("Pip", Gender.MALE, 80),
                new PostalElf("Penny", Gender.FEMALE, 60),
                new XmasFairy("Stella", Gender.FEMALE, 200),
                new Child("Tom", Gender.MALE, 8),
                new Reindeer("Rudolph", Gender.MALE, 5),
                new NorthernSpirit("Aurora", Gender.FEMALE, 300),
                new LivingSnowman("Frosty", Gender.MALE, 2));
    }

    @Test
    void constructorKeepsItsArguments() {
        Character c = new Elf("Buddy", Gender.MALE, 120);
        assertEquals("Buddy", c.getName());
        assertEquals(Gender.MALE, c.getGender());
        assertEquals(120, c.getAge());
    }

    @Test
    void everyCharacterStartsFedAndRested() {
        for (Character c : allCharacters()) {
            String who = c.getClass().getSimpleName();
            assertEquals(100, c.getHungerStatus(), who);
            assertEquals(100, c.getTirednessStatus(), who);
            assertTrue(c.getXmasMagicStatus() >= 0 && c.getXmasMagicStatus() <= 100, who);
            assertFalse(c.isResting(), who);
        }
    }

    @Test
    void everyCharacterHasANonBlankSound() {
        for (Character c : allCharacters()) {
            String sound = c.makeSound();
            assertTrue(sound != null && !sound.isBlank(),
                    c.getClass().getSimpleName() + " n'a pas de cri");
        }
    }

    @Test
    void toStringMentionsNameAndClass() {
        for (Character c : allCharacters()) {
            String text = c.toString();
            assertTrue(text.contains(c.getName()), text);
            assertTrue(text.contains(c.getClass().getSimpleName()), text);
        }
    }

    @Test
    void humanoidsAndCreaturesAreClassifiedCorrectly() {
        assertTrue(Humanoid.class.isInstance(new Elf("a", Gender.MALE, 1)));
        assertTrue(Humanoid.class.isInstance(new MischiviousElf("a", Gender.MALE, 1)));
        assertTrue(Humanoid.class.isInstance(new PostalElf("a", Gender.MALE, 1)));
        assertTrue(Humanoid.class.isInstance(new XmasFairy("a", Gender.FEMALE, 1)));
        assertTrue(Humanoid.class.isInstance(new Child("a", Gender.MALE, 1)));

        assertTrue(Creature.class.isInstance(new Reindeer("a", Gender.MALE, 1)));
        assertTrue(Creature.class.isInstance(new NorthernSpirit("a", Gender.MALE, 1)));
        assertTrue(Creature.class.isInstance(new LivingSnowman("a", Gender.MALE, 1)));

        assertFalse(Creature.class.isInstance(new Elf("a", Gender.MALE, 1)));
        assertFalse(Humanoid.class.isInstance(new Reindeer("a", Gender.MALE, 1)));
    }

    @Test
    void abilitiesMatchTheSubject() {
        Character elf = new Elf("a", Gender.MALE, 1);
        assertTrue(Worker.class.isInstance(elf));
        assertTrue(Entertainable.class.isInstance(elf));
        assertTrue(FantasticBeing.class.isInstance(elf));

        assertTrue(Worker.class.isInstance(new PostalElf("a", Gender.MALE, 1)));

        Character fairy = new XmasFairy("a", Gender.FEMALE, 1);
        assertTrue(Worker.class.isInstance(fairy));
        assertTrue(FantasticBeing.class.isInstance(fairy));

        assertTrue(Entertainable.class.isInstance(new Child("a", Gender.MALE, 1)));
        assertTrue(FantasticBeing.class.isInstance(new NorthernSpirit("a", Gender.MALE, 1)));
        assertTrue(FantasticBeing.class.isInstance(new LivingSnowman("a", Gender.MALE, 1)));

        Character reindeer = new Reindeer("a", Gender.MALE, 1);
        assertFalse(Worker.class.isInstance(reindeer));
        assertFalse(Entertainable.class.isInstance(reindeer));
        assertFalse(FantasticBeing.class.isInstance(reindeer));
    }

    @Test
    void subclassesRejectInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> new Elf(null, Gender.MALE, 10));
        assertThrows(IllegalArgumentException.class, () -> new Child("Tom", Gender.MALE, -1));
        assertThrows(IllegalArgumentException.class, () -> new Reindeer("", Gender.MALE, 5));
        assertThrows(IllegalArgumentException.class, () -> new XmasFairy("Stella", null, 5));
    }

    @Test
    void instancesDoNotShareTheirState() {
        Character first = new Reindeer("Rudolph", Gender.MALE, 5);
        Character second = new Reindeer("Comet", Gender.MALE, 6);
        first.changeHunger(-40);
        assertNotEquals(first.getHungerStatus(), second.getHungerStatus());
    }

    @Test
    void changeHungerAddsWithinBounds() {
        Character c = newCharacter();
        c.setHungerStatus(90);
        c.changeHunger(5);
        assertEquals(95, c.getHungerStatus());
    }

    @Test
    void changeHungerIsClamped() {
        Character c = newCharacter();
        c.changeHunger(500);
        assertEquals(Character.MAX_STAT, c.getHungerStatus());
        c.changeHunger(-500);
        assertEquals(Character.MIN_STAT, c.getHungerStatus());
    }

    @Test
    void changeTirednessAddsWithinBounds() {
        Character c = newCharacter();
        c.setTirednessStatus(90);
        c.changeTiredness(5);
        assertEquals(95, c.getTirednessStatus());
    }

    @Test
    void changeTirednessIsClamped() {
        Character c = newCharacter();
        c.changeTiredness(500);
        assertEquals(Character.MAX_STAT, c.getTirednessStatus());
        c.changeTiredness(-500);
        assertEquals(Character.MIN_STAT, c.getTirednessStatus());
    }
}
