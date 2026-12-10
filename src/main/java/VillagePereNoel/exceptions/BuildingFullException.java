package VillagePereNoel.exceptions;
/**
 * Signale qu'un bâtiment ne peut plus accueillir de personnage.
 *
 *
 * Type d'erreur.
 *
 * <p> Est levée si le bâtiment vers lequel on veut se déplacer est plein.
 */

public class BuildingFullException extends Exception {
    
    /**
     * Crée l'exception associée au nom du bâtiment plein.
     *
     * @param buildingName nom du bâtiment qui ne peut plus accueillir de personnage
     */
    public BuildingFullException(String buildingName) {
    
        super("Le batiment " + buildingName + " est plein");
    
    }

}