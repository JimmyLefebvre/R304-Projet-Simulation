package VillagePereNoel.village;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.Character.Gender;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.creatures.LivingSnowman;
import VillagePereNoel.Characters.creatures.NorthernSpirit;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.creatures.Werewolf;
import VillagePereNoel.Characters.humanoids.Child;
import VillagePereNoel.Characters.humanoids.Elf;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.buildings.Dormitory;
import VillagePereNoel.buildings.Enclosure;
import VillagePereNoel.buildings.Playground;

/**
 * Vérifie les rencontres funèbres : risque, conséquences et chasse des lycanthropes.
 */
class DeadlyEncountersTest {

    private final DeadlyEncounters alwaysDeadly = new DeadlyEncounters(p -> true);
    private final DeadlyEncounters neverDeadly = new DeadlyEncounters(p -> false);

    private final Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 40);
    private final Reindeer reindeer = new Reindeer("Rudolph", Gender.MALE, 6);
    private final Elf elf = new Elf("Tom", Gender.MALE, 130);
    private final Child child = new Child("Lily", Gender.FEMALE, 6);

    private final Playground playground = new Playground();
    private final Enclosure den = new Enclosure(true);
    private final Dormitory dormitory = new Dormitory();

    @BeforeEach
    @AfterEach
    void clearVillage() {
        CharactersList.getInstance().clear();
    }

    private static void place(Character c, Building b) throws Exception {
        CharactersList.getInstance().add(c);
        c.moveTo(b);
    }

    // ---------- risque ----------

    @Test
    void restingPreyIsMoreAtRiskThanNoisyPreyWhichIsMoreAtRiskThanQuietPrey() {
        double quiet = DeadlyEncounters.risk(wolf, elf);
        elf.setNoisy(true);
        double noisy = DeadlyEncounters.risk(wolf, elf);
        elf.rest();
        double resting = DeadlyEncounters.risk(wolf, elf);

        assertTrue(0 < quiet && quiet < noisy && noisy < resting && resting < 1);
    }

    @Test
    void werewolvesAreMoreDangerousThanEveryOtherCreature() {
        List<Character> others = List.of(reindeer,
                new LivingSnowman("Frosty", Gender.MALE, 3),
                new NorthernSpirit("Boreas", Gender.MALE, 900));

        for (Character other : others) {
            double risk = DeadlyEncounters.risk(other, elf);
            assertTrue(risk > 0 && risk < DeadlyEncounters.risk(wolf, elf));
        }
    }

    @Test
    void humanoidsNeverDevourAnyone() {
        assertEquals(0.0, DeadlyEncounters.risk(child, elf));
    }

    @Test
    void theDrawUsesTheRiskOfTheChosenPair() throws Exception {
        place(wolf, playground);
        place(elf, playground);
        elf.setNoisy(true);
        List<Double> draws = new ArrayList<>();

        new DeadlyEncounters(p -> {
            draws.add(p);
            return false;
        }).trigger(List.of(playground));

        assertEquals(List.of(DeadlyEncounters.risk(wolf, elf)), draws);
    }

    // ---------- conséquences ----------

    @Test
    void theVictimLeavesTheBuildingAndTheVillage() throws Exception {
        place(wolf, playground);
        place(elf, playground);

        DeadlyEncounter encounter = alwaysDeadly.trigger(List.of(playground)).orElseThrow();

        assertSame(wolf, encounter.predator());
        assertSame(elf, encounter.victim());
        assertSame(playground, encounter.place());
        assertTrue(encounter.witnesses().isEmpty());
        assertFalse(playground.getPresentCharacters().contains(elf));
        assertFalse(CharactersList.getInstance().contains(elf));
        assertNull(elf.getPosition());
        assertTrue(CharactersList.getInstance().contains(wolf));
    }

    @Test
    void thePredatorIsFedByItsVictim() throws Exception {
        wolf.setHungerStatus(10);
        place(wolf, playground);
        place(elf, playground);

        alwaysDeadly.trigger(List.of(playground));

        assertEquals(Character.MAX_STAT, wolf.getHungerStatus());
    }

    @Test
    void onlyHumanoidsInTheSameBuildingAreShocked() throws Exception {
        Elf farAway = new Elf("Pip", Gender.MALE, 90);
        place(wolf, playground);
        place(reindeer, playground);
        place(elf, playground);
        place(child, playground);
        place(farAway, dormitory);

        DeadlyEncounter encounter = alwaysDeadly.trigger(List.of(playground, dormitory)).orElseThrow();

        Character survivor = encounter.victim() == elf ? child : elf;
        assertEquals(List.of(survivor), encounter.witnesses());
        assertEquals(Character.INITIAL_MAGIC - DeadlyEncounters.WITNESS_MAGIC_LOSS, survivor.getXmasMagicStatus());
        assertEquals(Character.INITIAL_MAGIC, farAway.getXmasMagicStatus());
        assertEquals(Character.INITIAL_MAGIC, wolf.getXmasMagicStatus());
        assertEquals(Character.INITIAL_MAGIC, reindeer.getXmasMagicStatus());
    }

    @Test
    void aRestingHumanoidCanBeDevouredInAnOpenEnclosure() throws Exception {
        place(wolf, den);
        place(elf, den);
        assertTrue(elf.isResting());

        assertSame(elf, alwaysDeadly.trigger(List.of(den)).orElseThrow().victim());
    }

    @Test
    void nothingHappensWhenTheDrawFails() throws Exception {
        place(wolf, playground);
        place(elf, playground);
        place(child, playground);

        assertEquals(Optional.empty(), neverDeadly.trigger(List.of(playground)));

        assertEquals(3, playground.getNbPresentCharacters());
        assertEquals(3, CharactersList.getInstance().size());
        assertEquals(Character.INITIAL_MAGIC, child.getXmasMagicStatus());
    }

    // ---------- situations sans danger ----------

    @Test
    void anEmptyVillageIsSafe() {
        assertTrue(alwaysDeadly.trigger(List.of()).isEmpty());
        assertTrue(alwaysDeadly.trigger(List.of(playground, den)).isEmpty());
    }

    @Test
    void creaturesNeverDevourEachOther() throws Exception {
        place(wolf, playground);
        place(reindeer, playground);

        assertTrue(alwaysDeadly.trigger(List.of(playground)).isEmpty());
        assertEquals(2, playground.getNbPresentCharacters());
    }

    // ---------- chasse des lycanthropes ----------

    @Test
    void werewolvesHowl() {
        assertFalse(wolf.makeSound().isBlank());
    }

    @Test
    void aHungryWerewolfJoinsHumanoidsAndCanDevourThem() throws Exception {
        wolf.setHungerStatus(DeadlyEncounters.HUNTING_HUNGER);
        place(wolf, den);
        place(elf, playground);

        assertTrue(alwaysDeadly.trigger(List.of(den, playground)).isPresent());

        assertSame(playground, wolf.getPosition());
        assertEquals(0, den.getNbPresentCharacters());
    }

    @Test
    void aWellFedWerewolfStaysInItsDen() throws Exception {
        wolf.setHungerStatus(DeadlyEncounters.HUNTING_HUNGER + 1);
        place(wolf, den);
        place(elf, playground);

        assertTrue(alwaysDeadly.trigger(List.of(den, playground)).isEmpty());
        assertSame(den, wolf.getPosition());
    }

    @Test
    void aWerewolfCannotEnterADormitory() throws Exception {
        wolf.setHungerStatus(0);
        place(wolf, den);
        place(elf, dormitory);

        assertTrue(alwaysDeadly.trigger(List.of(den, dormitory)).isEmpty());
        assertSame(den, wolf.getPosition());
    }

    @Test
    void aWerewolfCannotEnterAFullBuilding() throws Exception {
        playground.setWelcomingCapacity(1);
        wolf.setHungerStatus(0);
        place(wolf, den);
        place(elf, playground);

        assertTrue(alwaysDeadly.trigger(List.of(den, playground)).isEmpty());
        assertSame(den, wolf.getPosition());
    }

    @Test
    void otherHungryCreaturesDoNotHunt() throws Exception {
        reindeer.setHungerStatus(0);
        place(reindeer, den);
        place(elf, playground);

        assertTrue(alwaysDeadly.trigger(List.of(den, playground)).isEmpty());
        assertSame(den, reindeer.getPosition());
    }

    // ---------- compte rendu ----------

    @Test
    void theReportNamesThePlaceThePredatorAndTheVictim() {
        String text = new DeadlyEncounter(wolf, elf, playground, List.of(child)).describe();

        assertTrue(text.contains("Aire de jeux"));
        assertTrue(text.contains("Fenrir a dévoré Tom"));
        assertTrue(text.contains("1 témoin(s)"));
    }

    @Test
    void theReportKeepsItsOwnListOfWitnesses() {
        List<Character> witnesses = new ArrayList<>(List.of(child));
        DeadlyEncounter encounter = new DeadlyEncounter(wolf, elf, playground, witnesses);
        witnesses.clear();

        assertEquals(List.of(child), encounter.witnesses());
        assertThrows(UnsupportedOperationException.class, () -> encounter.witnesses().clear());
    }
}
