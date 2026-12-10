package VillagePereNoel.exceptions;

/**
 * Signale qu'un personnage n'est pas autorisé dans un bâtiment.
 *
 *
 * Type d'erreur.
 *
 * <p> Est levée si le bâtiment vers lequel on veut déplacer un certain personnage n'accepte pas ce type de personnage.
 */

public class ForbiddenCharacterException extends Exception {
    
    /**
     * Crée l'exception associée au nom du personnage refusé.
     *
     * @param characterName nom du personnage qui n'a pas accès au bâtiment
     */
    public ForbiddenCharacterException(String characterName) {
    
        super("Le personnage " + characterName + " n'a pas accès à ce bâtiment");
    
    }

}
