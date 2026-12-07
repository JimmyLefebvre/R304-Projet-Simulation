package VillagePereNoel.exceptions;


/**
 *
 * Type d'erreur.
 *
 * <p> Est levée si le joueur n'a plus d'action possible et que la simulation touche donc à sa fin.
 */

public class NoActionLeftException extends Exception{

    NoActionLeftException(){

        super("Vous n'avez plus d'action disponibles. La simulation est terminée.");

    }
    
}
