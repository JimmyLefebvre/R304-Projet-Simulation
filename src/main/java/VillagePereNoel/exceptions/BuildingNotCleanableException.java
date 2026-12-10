package VillagePereNoel.exceptions;

/**
 * Signale qu'un bâtiment ne peut pas être nettoyé dans son état actuel.
 *
 *
 * Type d'erreur.
 *
 * <p> Est levée si le bâtiment que l'on veut nettoyer n'est pas nettoyable pour une quelconque raison.
 */
public class BuildingNotCleanableException extends Exception {
   
    /**
     * Crée l'exception avec la raison empêchant le nettoyage.
     *
     * @param reason raison pour laquelle le bâtiment ne peut pas être nettoyé
     */
    public BuildingNotCleanableException(String reason) {
    
        super("Ce bâtiment ne peut pas être nettoyé car " + reason);
    
    }

}