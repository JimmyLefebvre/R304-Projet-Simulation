package VillagePereNoel.exceptions;

/**
 * Signale une erreur générale survenue dans les opérations du village.
 *
 *
 * Type d'erreur.
 *
 * <p> Un type d'exception quelconque qui peut être utilisé pour lever d'autres erreurs que celles déjà définies.
 */

public class VillageExceptions extends Exception {

    /**
     * Crée l'exception avec son message explicatif.
     *
     * @param errorMessage message décrivant l'erreur
     */
    public VillageExceptions(String errorMessage){

        super (errorMessage) ;

    }
    
}
