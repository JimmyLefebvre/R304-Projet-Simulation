package VillagePereNoel.Characters.humanoids;

import VillagePereNoel.Characters.Character;

/**
 * Marque les types de personnages humanoïdes autorisés dans les lieux réservés aux humanoïdes.
 */
public sealed interface Humanoid permits Elf, XmasFairy, Child  {
    
}
