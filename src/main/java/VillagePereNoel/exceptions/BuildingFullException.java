package VillagePereNoel.exceptions;
/**
 *
 * Type d'erreur.
 *
 * <p> Est levée si le bâtiment vers lequel on veut se déplacer est plein.
 */
public class BuildingFullException extends Exception{

    BuildingFullException(String buildingName){

        super("Le batiment " + buildingName + " est plein");

    }
    
}
