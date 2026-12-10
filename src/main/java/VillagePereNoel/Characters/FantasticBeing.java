package VillagePereNoel.Characters;
/**
 *
 * Interface des personnages qui sont fantastiques
 *
 * <p>Donnée aux personnages de type lutin ({@code Elf}), fée de Noël({@code XmasFairy}), lycanthrope({@code Werewolf}), bonhomme de neige vivants ({@code LivingSnowman} et esprit du nord ({@code NorthernSpirit})) .
 */
public interface FantasticBeing {
    /**
     * Permet à un personnage fantastique d'effectuer son comportement propre.
     *
     * <p>Un personnage qui effectue son activité propre voit sa magie de Noël augmenter.
     *
     *
     */
    public void behaveFantastically() ;
    
}
