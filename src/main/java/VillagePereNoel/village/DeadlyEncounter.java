package VillagePereNoel.village;

import java.util.List;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.buildings.Building;

/**
 * Compte rendu d'une rencontre funèbre : une créature a dévoré un humanoïde.
 *
 * @param predator créature qui a attaqué
 * @param victim humanoïde dévoré
 * @param place bâtiment où la scène a eu lieu
 * @param witnesses humanoïdes qui ont assisté à la scène
 */
public record DeadlyEncounter(Character predator, Character victim, Building place, List<Character> witnesses) {

    /**
     * Crée le compte rendu avec une copie non modifiable des témoins.
     */
    public DeadlyEncounter {
        witnesses = List.copyOf(witnesses);
    }

    /**
     * Raconte la rencontre en une phrase destinée au joueur.
     *
     * @return description de la rencontre
     */
    public String describe() {
        return "Rencontre funèbre (" + place.getName() + ") : " + predator.getName()
                + " a dévoré " + victim.getName() + " devant " + witnesses.size() + " témoin(s).";
    }
}
