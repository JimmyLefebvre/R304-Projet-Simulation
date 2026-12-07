package VillagePereNoel.utils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Generic top-down merge sort, stable, sorting the list in place. */
public final class MergeSort {

    private MergeSort() {}

    /** Sorts the list in place according to the comparator. */
    public static <T> void sort(List<T> list, Comparator<? super T> cmp) {
        if (list.size() <= 1) {
            return;
        }
        int mid = list.size() / 2;
        List<T> left = new ArrayList<>(list.subList(0, mid));
        List<T> right = new ArrayList<>(list.subList(mid, list.size()));
        sort(left, cmp);
        sort(right, cmp);
        merge(list, left, right, cmp);
    }

    /** Merges two sorted lists into the target list using two indices. */
    private static <T> void merge(List<T> target, List<T> left, List<T> right, Comparator<? super T> cmp) {
        List<T> tmp = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (cmp.compare(left.get(i), right.get(j)) <= 0) {
                tmp.add(left.get(i++));
            } else {
                tmp.add(right.get(j++));
            }
        }
        while (i < left.size()) tmp.add(left.get(i++));
        while (j < right.size()) tmp.add(right.get(j++));
        for (int k = 0; k < tmp.size(); k++) {
            target.set(k, tmp.get(k));
        }
    }
}