package org.example.algorithms;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Bubble sort implementation.
 *
 * <p>The algorithm repeatedly walks through the array, compares neighbouring
 * elements and swaps them if they are in the wrong order. After each pass the
 * largest remaining element "bubbles up" to its final position at the end.
 *
 * <ul>
 *   <li>Time complexity: O(n²) worst/average case, O(n) best case
 *       (already sorted input, thanks to the early-exit check).</li>
 *   <li>Space complexity: O(1) – sorts in place.</li>
 *   <li>Stable: equal elements keep their relative order.</li>
 * </ul>
 */
public final class BubbleSort {

    private BubbleSort() {
        // Utility class – no instances.
    }

    /**
     * Sorts an array of {@code int} values in ascending order, in place.
     *
     * @param array the array to sort; must not be {@code null}
     */
    public static void sort(int[] array) {
        Objects.requireNonNull(array, "array must not be null");

        for (int pass = 0; pass < array.length - 1; pass++) {
            boolean swapped = false;

            // The last `pass` elements are already in their final position.
            for (int i = 0; i < array.length - 1 - pass; i++) {
                if (array[i] > array[i + 1]) {
                    int tmp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = tmp;
                    swapped = true;
                }
            }

            // No swaps during a full pass means the array is already sorted.
            if (!swapped) {
                return;
            }
        }
    }

    /**
     * Sorts an array of objects in place using the given comparator.
     *
     * @param array      the array to sort; must not be {@code null}
     * @param comparator defines the order; must not be {@code null}
     * @param <T>        element type
     */
    public static <T> void sort(T[] array, Comparator<? super T> comparator) {
        Objects.requireNonNull(array, "array must not be null");
        Objects.requireNonNull(comparator, "comparator must not be null");

        for (int pass = 0; pass < array.length - 1; pass++) {
            boolean swapped = false;

            for (int i = 0; i < array.length - 1 - pass; i++) {
                if (comparator.compare(array[i], array[i + 1]) > 0) {
                    T tmp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = tmp;
                    swapped = true;
                }
            }

            if (!swapped) {
                return;
            }
        }
    }

    /** Small demo: run with {@code java org.example.algorithms.BubbleSort}. */
    public static void main(String[] args) {
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Before: " + Arrays.toString(numbers));
        sort(numbers);
        System.out.println("After:  " + Arrays.toString(numbers));

        String[] names = {"Lena", "anton", "Max", "jonas"};
        sort(names, String.CASE_INSENSITIVE_ORDER);
        System.out.println("Names:  " + Arrays.toString(names));
    }
}
