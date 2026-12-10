package VillagePereNoel.Characters.creatures;

import VillagePereNoel.Characters.Character;

/**
 * Marque les créatures du village, limitées aux types explicitement autorisés.
 */
public sealed interface Creature permits Reindeer, Werewolf, LivingSnowman, NorthernSpirit{
    
}
