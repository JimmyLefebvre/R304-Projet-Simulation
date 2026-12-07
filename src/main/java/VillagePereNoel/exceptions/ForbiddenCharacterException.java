package VillagePereNoel.exceptions;

/**
 *
 * Type d'erreur.
 *
 * <p> Est levée si le bâtiment vers lequel on veut déplacer un certain personnage n'accepte pas ce type de personnage.
 */

public class ForbiddenCharacterException extends Exception{

    ForbiddenCharacterException (String characterName){

        super("Le personnage " + characterName + " n'a pas accès à ce bâtiment") ;

    }
    
}
