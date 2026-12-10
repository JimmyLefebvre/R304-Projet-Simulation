package VillagePereNoel.village;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.DoublePredicate;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.Characters.CharactersList;
import VillagePereNoel.Characters.creatures.Creature;
import VillagePereNoel.Characters.creatures.LivingSnowman;
import VillagePereNoel.Characters.creatures.NorthernSpirit;
import VillagePereNoel.Characters.creatures.Reindeer;
import VillagePereNoel.Characters.creatures.Werewolf;
import VillagePereNoel.Characters.humanoids.Humanoid;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.exceptions.BuildingFullException;
import VillagePereNoel.exceptions.ForbiddenCharacterException;
import VillagePereNoel.utils.RandomUtils;

/**
 * Règles des rencontres funèbres, où une créature peut dévorer un humanoïde du même bâtiment.
 *
 * <p>Le risque dépend de la proie (au repos, bruyante ou discrète) et de la créature, les
 * lycanthropes étant les plus dangereux. Un lycanthrope affamé peut aussi rejoindre des
 * humanoïdes, à condition que leur bâtiment l'accepte et ne soit pas plein.
 */
public class DeadlyEncounters {

    /** Risque d'être dévoré par un lycanthrope quand la proie se repose. */
    static final double RESTING_RISK = 0.75;
    /** Risque d'être dévoré par un lycanthrope quand la proie est bruyante. */
    static final double NOISY_RISK = 0.5;
    /** Risque d'être dévoré par un lycanthrope quand la proie est éveillée et discrète. */
    static final double QUIET_RISK = 0.25;

    /** Férocité d'un lycanthrope, qui sert de référence aux autres créatures. */
    static final double WEREWOLF_FEROCITY = 1.0;
    /** Férocité des créatures qui n'attaquent qu'exceptionnellement. */
    static final double OTHER_FEROCITY = 0.2;

    /** Niveau de faim à partir duquel un lycanthrope part en chasse (100 = rassasié). */
    static final int HUNTING_HUNGER = 80;
    /** Magie de Noël perdue par chaque humanoïde témoin de la scène. */
    static final int WITNESS_MAGIC_LOSS = 30;

    private final DoublePredicate chance;

    /**
     * Crée les rencontres avec les tirages aléatoires de la simulation.
     */
    public DeadlyEncounters() {
        this(RandomUtils::chance);
    }

    /**
     * Crée les rencontres avec un tirage choisi, ce qui permet de les tester sans hasard.
     *
     * @param chance indique si un événement de probabilité donnée se produit
     */
    DeadlyEncounters(DoublePredicate chance) {
        this.chance = chance;
    }

    /**
     * Fait chasser un lycanthrope affamé, puis tente une rencontre dans un des bâtiments où
     * créatures et humanoïdes se côtoient.
     *
     * @param buildings bâtiments du village
     * @return la rencontre, ou un résultat vide si personne n'a été dévoré
     */
    public Optional<DeadlyEncounter> trigger(List<Building> buildings) {
        sendWerewolfHunting(buildings);

        List<Building> dangerousPlaces = new ArrayList<>();
        for (Building b : buildings) {
            if (!occupants(b, Creature.class).isEmpty() && !occupants(b, Humanoid.class).isEmpty()) {
                dangerousPlaces.add(b);
            }
        }
        if (dangerousPlaces.isEmpty()) {
            return Optional.empty();
        }

        Building place = RandomUtils.pick(dangerousPlaces);
        Character predator = RandomUtils.weightedPick(
                occupants(place, Creature.class), DeadlyEncounters::ferocity);
        Character prey = RandomUtils.weightedPick(
                occupants(place, Humanoid.class), DeadlyEncounters::vulnerability);

        if (!chance.test(risk(predator, prey))) {
            return Optional.empty();
        }
        return Optional.of(devour(predator, prey, place));
    }

    /**
     * Calcule la probabilité que la créature dévore la proie lors d'une rencontre.
     *
     * @param predator créature qui attaque
     * @param prey humanoïde visé
     * @return probabilité entre 0 et 1
     */
    static double risk(Character predator, Character prey) {
        return ferocity(predator) * vulnerability(prey);
    }

    private static double vulnerability(Character prey) {
        if (prey.isResting()) {
            return RESTING_RISK;
        }
        return prey.isNoisy() ? NOISY_RISK : QUIET_RISK;
    }

    private static double ferocity(Character predator) {
        if (!(predator instanceof Creature creature)) {
            return 0;
        }
        // Creature est scellée : ajouter une espèce oblige à choisir ici sa férocité.
        return switch (creature) {
            case Werewolf werewolf -> WEREWOLF_FEROCITY;
            case Reindeer reindeer -> OTHER_FEROCITY;
            case LivingSnowman snowman -> OTHER_FEROCITY;
            case NorthernSpirit spirit -> OTHER_FEROCITY;
        };
    }

    /** Envoie un lycanthrope affamé et encore isolé vers des humanoïdes, si un bâtiment l'accepte. */
    private void sendWerewolfHunting(List<Building> buildings) {
        List<Character> hunters = new ArrayList<>();
        List<Building> huntingGrounds = new ArrayList<>();
        for (Building b : buildings) {
            if (!occupants(b, Humanoid.class).isEmpty()) {
                huntingGrounds.add(b);
                continue;
            }
            for (Character wolf : occupants(b, Werewolf.class)) {
                if (wolf.getHungerStatus() <= HUNTING_HUNGER) {
                    hunters.add(wolf);
                }
            }
        }
        if (hunters.isEmpty()) {
            return;
        }

        Character hunter = RandomUtils.pick(hunters);
        huntingGrounds.removeIf(b -> !b.isAllowed(hunter) || b.isFull());
        if (huntingGrounds.isEmpty()) {
            return;
        }
        try {
            hunter.moveTo(RandomUtils.pick(huntingGrounds));
        } catch (ForbiddenCharacterException | BuildingFullException e) {
            throw new IllegalStateException("Le terrain de chasse venait d'être validé.", e);
        }
    }

    /** Retire la proie du village, rassasie la créature et choque les humanoïdes présents. */
    private DeadlyEncounter devour(Character predator, Character prey, Building place) {
        place.removeCharacter(prey);
        prey.setPosition(null);
        CharactersList.getInstance().remove(prey);
        predator.changeHunger(Character.MAX_STAT);

        List<Character> witnesses = occupants(place, Humanoid.class);
        for (Character witness : witnesses) {
            witness.decreaseMagic(WITNESS_MAGIC_LOSS);
        }
        return new DeadlyEncounter(predator, prey, place, witnesses);
    }

    private static List<Character> occupants(Building building, Class<?> type) {
        List<Character> result = new ArrayList<>();
        for (Character c : building.getPresentCharacters()) {
            if (type.isInstance(c)) {
                result.add(c);
            }
        }
        return result;
    }
}
