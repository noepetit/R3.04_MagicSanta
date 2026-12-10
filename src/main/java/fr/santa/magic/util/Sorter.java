package fr.santa.magic.util;

import java.util.Comparator;
import java.util.List;

/**
 * Sorts lists using insertion sort.
 */
public final class Sorter {

    /**
     * Prevents instantiation of this utility class.
     */
    private Sorter() {
    }

    /**
     * Sorts the list in place using the given comparator.
     *
     * @param list the list to sort
     * @param comparator the order to use
     * @param <T> the type of the items
     */
    public static <T> void sort(List<T> list, Comparator<? super T> comparator) {
        for (int i = 1; i < list.size(); i++) {
            T element = list.get(i);
            int j = i;

            while (j > 0 && comparator.compare(list.get(j - 1), element) > 0) {
                list.set(j, list.get(j - 1));
                j--;
            }

            list.set(j, element);
        }
    }
}
