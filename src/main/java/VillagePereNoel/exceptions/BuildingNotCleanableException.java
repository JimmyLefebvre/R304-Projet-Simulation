package VillagePereNoel.exceptions;

/**
 *
 * Type d'erreur.
 *
 * <p> Est levée si le bâtiment que l'on veut nettoyer n'est pas nettoyable pour une quelconque raison.
 */
public class BuildingNotCleanableException extends Exception{

    BuildingNotCleanableException(String errorMessage){

        super("Ce bâtiment ne peut pas être nettoyer car " + errorMessage) ;

    }
    
}
