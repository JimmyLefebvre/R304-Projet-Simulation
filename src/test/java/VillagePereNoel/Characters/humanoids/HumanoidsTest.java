package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Character.Gender;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.creatures.Reindeer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Vérifie les types, les capacités et les activités des humanoïdes.
 */
class HumanoidsTest {

    @BeforeEach
    void emptyVillage() {
        CharactersList.getInstance().clear();
    }

    /** Fixe la magie à une valeur connue, quelle que soit la valeur de départ. */
    private static void setMagic(Character c, int value) {
        c.decreaseMagic(100);
        c.increaseMagic(value);
    }

    @Test
    void eachHumanoidHasItsOwnSound() {
        assertEquals("Hihihihi", new Elf("a", Gender.MALE, 10).makeSound());
        assertEquals("Gnahahahaha", new MischiviousElf("a", Gender.MALE, 10).makeSound());
        assertEquals("Votre courrier est là", new PostalElf("a", Gender.MALE, 10).makeSound());
        assertEquals("Twinkle twinkle", new XmasFairy("a", Gender.FEMALE, 10).makeSound());
        assertEquals("Hahahahaha", new Child("a", Gender.MALE, 8).makeSound());
    }

    @Test
    void elfIsSealedAndPermitsOnlyItsTwoSubclasses() {
        assertTrue(Elf.class.isSealed());
        List<Class<?>> permitted = List.of(Elf.class.getPermittedSubclasses());
        assertEquals(2, permitted.size());
        assertTrue(permitted.contains(MischiviousElf.class));
        assertTrue(permitted.contains(PostalElf.class));
    }

    @Test
    void everyHumanoidTypeIsAHumanoid() {
        assertInstanceOf(Humanoid.class, new Elf("a", Gender.MALE, 1));
        assertInstanceOf(Humanoid.class, new MischiviousElf("a", Gender.MALE, 1));
        assertInstanceOf(Humanoid.class, new PostalElf("a", Gender.MALE, 1));
        assertInstanceOf(Humanoid.class, new XmasFairy("a", Gender.FEMALE, 1));
        assertInstanceOf(Humanoid.class, new Child("a", Gender.MALE, 1));
    }

    @Test
    void actionsOutsideABuildingAreRefused() {
        assertThrows(IllegalStateException.class, new Elf("a", Gender.MALE, 1)::work);
        assertThrows(IllegalStateException.class, new PostalElf("a", Gender.MALE, 1)::work);
        assertThrows(IllegalStateException.class, new XmasFairy("a", Gender.FEMALE, 1)::work);
        assertThrows(IllegalStateException.class, new Elf("a", Gender.MALE, 1)::entertain);
        assertThrows(IllegalStateException.class, new XmasFairy("a", Gender.FEMALE, 1)::behaveFantastically);
    }

    @Test
    void childCanEntertainAnywhereAndGainsMagic() {
        Child child = new Child("Tom", Gender.MALE, 8);
        setMagic(child, 50);
        child.entertain();
        assertTrue(child.getXmasMagicStatus() > 50);
    }

    @Test
    void prankRaisesIdleHumanoidsAndLowersCreatures() {
        MischiviousElf prankster = new MischiviousElf("Pip", Gender.MALE, 50);
        Elf elf = new Elf("Buddy", Gender.MALE, 100);
        Child child = new Child("Tom", Gender.MALE, 8);
        Reindeer reindeer = new Reindeer("Rudolph", Gender.MALE, 5);
        for (Character c : List.of(elf, child, reindeer)) {
            CharactersList.getInstance().add(c);
            setMagic(c, 50);
        }

        prankster.PlayPrank();

        int elfGain = elf.getXmasMagicStatus() - 50;
        int childGain = child.getXmasMagicStatus() - 50;
        int reindeerLoss = 50 - reindeer.getXmasMagicStatus();
        assertTrue(elfGain > 0, "un humanoïde au repos doit gagner de la magie");
        assertEquals(2 * elfGain, childGain, "l'enfant gagne le double");
        assertEquals(elfGain, reindeerLoss, "la créature perd autant qu'un humanoïde gagne");
    }
}