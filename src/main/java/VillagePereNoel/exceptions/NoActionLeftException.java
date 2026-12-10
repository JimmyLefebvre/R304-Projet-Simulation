package VillagePereNoel.exceptions;


/**
 * Signale que le Père Noël a épuisé ses actions disponibles pour l'intervalle courant.
 *
 *
 * Type d'erreur.
 *
 * <p> Est levée si le joueur n'a plus d'action possible et que la simulation touche donc à sa fin.
 */

public class NoActionLeftException extends Exception{

    /**
     * Crée l'exception indiquant qu'aucune action ne peut plus être effectuée.
     */
    public NoActionLeftException(){

        super("Vous n'avez plus d'action disponibles. La simulation est terminée.");

    }
    
}
