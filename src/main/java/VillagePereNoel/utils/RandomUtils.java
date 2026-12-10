package VillagePereNoel.utils;

import java.util.List;
import java.util.Random;
import java.util.function.ToDoubleFunction;

/**
 * Fournit les tirages aléatoires partagés par les simulations.
 *
 * <p>Random helpers shared by the simulations.
 */
public final class RandomUtils {

    private static final Random RANDOM = new Random();

    private RandomUtils() {}

    /**
     * Retourne {@code true} avec la probabilité indiquée.
     *
     * <p>Returns true with probability p (0 to 1).
     *
     * @param p probabilité de réussite
     * @return résultat du tirage
     */
    public static boolean chance(double p) {
        return RANDOM.nextDouble() < p;
    }

    /**
     * Tire un entier entre les bornes incluses.
     *
     * <p>Returns an integer in [min, max], bounds included.
     *
     * @param min borne minimale
     * @param max borne maximale
     * @return entier tiré dans l'intervalle
     * @throws IllegalArgumentException si {@code min} est supérieur à {@code max}
     */
    public static int between(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min > max: " + min + " > " + max);
        }
        return min + RANDOM.nextInt(max - min + 1);
    }

    /**
     * Tire un élément aléatoire de la liste.
     *
     * <p>Returns a random element of the list.
     *
     * @param list liste non vide à utiliser
     * @param <T> type des éléments
     * @return élément tiré
     * @throws IllegalArgumentException si la liste est nulle ou vide
     */
    public static <T> T pick(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Cannot pick from an empty list");
        }
        return list.get(RANDOM.nextInt(list.size()));
    }

    /**
     * Tire un élément selon une probabilité proportionnelle à son poids.
     *
     * <p>Returns a random element, chosen with probability proportional to its weight.
     *
     * @param list liste d'éléments à utiliser
     * @param weight fonction qui fournit le poids de chaque élément
     * @param <T> type des éléments
     * @return élément tiré selon son poids
     * @throws IllegalArgumentException si la liste est nulle, vide ou si le poids total n'est pas positif
     */
    public static <T> T weightedPick(List<T> list, ToDoubleFunction<T> weight) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Cannot pick from an empty list");
        }
        double total = 0;
        for (T item : list) {
            total += weight.applyAsDouble(item);
        }
        if (total <= 0) {
            throw new IllegalArgumentException("Total weight must be positive");
        }
        double draw = RANDOM.nextDouble() * total;
        double cumulative = 0;
        for (T item : list) {
            cumulative += weight.applyAsDouble(item);
            if (draw < cumulative) {
                return item;
            }
        }
        return list.get(list.size() - 1);
    }
}