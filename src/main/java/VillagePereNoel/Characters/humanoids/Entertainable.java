package VillagePereNoel.Characters.humanoids;
/**
 *
 * Interface des personnages qui peuvent être divertis.
 *
 * <p>Donnée aux humanoids de type enfants visiteurs ({@code Child}) et les lutins({@code Elf}).
 */
public interface Entertainable {

/**
 *Divertit un personnage de qui peut être diverti.
 *
 * <p>Le fait de se divertir augmente la magie de Noël du personnage. 
 *
 * 
 */
    public void entertain() ;
    
}
