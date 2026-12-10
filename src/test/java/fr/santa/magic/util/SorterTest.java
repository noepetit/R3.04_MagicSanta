package fr.santa.magic.util;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the insertion sort.
 */
class SorterTest {

    @Test
    void sortsListsOfIntegers() {
        checkSort(List.of(), List.of());
        checkSort(List.of(7), List.of(7));
        checkSort(List.of(1, 2, 3), List.of(1, 2, 3));
        checkSort(List.of(3, 2, 1), List.of(1, 2, 3));
        checkSort(List.of(3, 1, 3, 2), List.of(1, 2, 3, 3));
    }

    private void checkSort(List<Integer> input, List<Integer> expected) {
        List<Integer> list = new ArrayList<>(input);
        Sorter.sort(list, Comparator.naturalOrder());
        assertEquals(expected, list);
    }
}