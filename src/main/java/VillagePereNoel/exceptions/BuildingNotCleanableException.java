package VillagePereNoel.exceptions;

/**
 *
 * Type d'erreur.
 *
 * <p> Est levée si le bâtiment que l'on veut nettoyer n'est pas nettoyable pour une quelconque raison.
 */
public class BuildingNotCleanableException extends Exception {
   
    public BuildingNotCleanableException(String reason) {
    
        super("Ce bâtiment ne peut pas être nettoyé car " + reason);
    
    }

}