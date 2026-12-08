package VillagePereNoel.utils;

import java.util.List;
import java.util.Random;
import java.util.function.ToDoubleFunction;

/** Random helpers shared by the simulations. */
public final class RandomUtils {

    private static final Random RANDOM = new Random();

    private RandomUtils() {}

    /** Returns true with probability p (0 to 1). */
    public static boolean chance(double p) {
        return RANDOM.nextDouble() < p;
    }

    /** Returns an integer in [min, max], bounds included. */
    public static int between(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min > max: " + min + " > " + max);
        }
        return min + RANDOM.nextInt(max - min + 1);
    }

    /** Returns a random element of the list. */
    public static <T> T pick(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Cannot pick from an empty list");
        }
        return list.get(RANDOM.nextInt(list.size()));
    }

    /** Returns a random element, chosen with probability proportional to its weight. */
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