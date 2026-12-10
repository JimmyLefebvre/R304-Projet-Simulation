package VillagePereNoel.simulation;

/**
 * Contrat du patron Strategy utilisé par les simulations du projet.
 */
public interface Simulation {

    /**
     * Retourne le nom de cette simulation.
     *
     * @return le nom de la simulation
     */
    String getName();

    /**
     * Lance une partie et rend la main lorsque celle-ci est terminée.
     */
    void start();
}
