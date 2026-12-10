package VillagePereNoel.Characters ;

import VillagePereNoel.utils.MergeSort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * Liste unique de tous les personnages du village (singleton).
 *
 * <p>Les méthodes sont synchronisées, car la simulation temporelle et le menu
 * du Père Noël y accèdent depuis deux threads différents.
 */
public class CharactersList implements Iterable<Character> {

    private static CharactersList instance;
    private final List<Character> characters = new ArrayList<>();

    private CharactersList() {}

    /**
     * Renvoie l'unique instance de la liste.
     *
     * @return instance partagée de la liste
     */
    public static synchronized CharactersList getInstance() {
        if (instance == null) {
            instance = new CharactersList();
        }
        return instance;
    }

    /**
     * Ajoute un personnage ; un personnage nul est ignoré.
     *
     * @param c personnage à ajouter
     */
    public synchronized void add(Character c) {
        if (c != null) {
            characters.add(c);
        }
    }

    /**
     * Retire un personnage ; renvoie {@code true} s'il était présent.
     *
     * @param c personnage à retirer
     * @return {@code true} si le personnage était présent
     */
    public synchronized boolean remove(Character c) {
        return characters.remove(c);
    }

    /**
     * Indique si le personnage est dans la liste.
     *
     * @param c personnage recherché
     * @return {@code true} si le personnage est présent
     */
    public synchronized boolean contains(Character c) {
        return characters.contains(c);
    }

    /**
     * Renvoie le nombre de personnages.
     *
     * @return nombre de personnages dans la liste
     */
    public synchronized int size() {
        return characters.size();
    }

    /** Vide la liste ; nécessaire pour relancer une partie, car le singleton survit. */
    public synchronized void clear() {
        characters.clear();
    }

    /**
     * Renvoie une copie non modifiable de la liste.
     *
     * @return copie non modifiable des personnages
     */
    public synchronized List<Character> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(characters));
    }

    /**
     * Renvoie les personnages d'un type donné.
     *
     * @param type la classe ou l'interface recherchée (par exemple {@code Worker.class})
     * @param <T> le type des éléments renvoyés
     * @return les personnages qui sont des instances de {@code type}
     */
    public synchronized <T> List<T> filter(Class<T> type) {
        List<T> result = new ArrayList<>();
        for (Character c : characters) {
            if (type.isInstance(c)) {
                result.add(type.cast(c));
            }
        }
        return result;
    }

    /**
     * Renvoie une copie triée par le comparateur, sans modifier la liste d'origine.
     *
     * @param comparator comparateur utilisé pour le tri
     * @return copie triée des personnages
     */
    public synchronized List<Character> sortBy(Comparator<? super Character> comparator) {
        List<Character> sorted = new ArrayList<>(characters);
        MergeSort.sort(sorted, comparator);
        return sorted;
    }

    /**
     * Parcourt une copie de la liste : on peut donc la parcourir pendant qu'un autre
     * thread ajoute ou retire des personnages, sans {@code ConcurrentModificationException}.
     *
     * @return itérateur sur une copie des personnages
     */
    @Override
    public synchronized Iterator<Character> iterator() {
        return new ArrayList<>(characters).iterator();
    }
}