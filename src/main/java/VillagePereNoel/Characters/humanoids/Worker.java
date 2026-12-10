package VillagePereNoel.Characters.humanoids;

/**
 *
 * Interface des personnages Travailleurs.
 *
 * <p>Donnée aux humanoids de type lutins ({@code Elf}), elfes postiers({@code PostalElf}) et fées de Noël ({@code XmasFairy}).
 */

public interface Worker {

/**
 * Fait travailler un personnage de type travailleur
 *
 * <p>Une personnage qui n'a pas fini de travaillé ou qui n'a plus assez d'énergie ne peut pas travailler à nouveau.
 * De plus chaque travail effectué fait gagner de la magie au personnage.
 *
 * 
 * @throws IllegalStateException si le lieu de travail ou l'état du personnage ne permet pas de travailler
 */
    public void work() ;
    
}
