package org.example.algorithms;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BubbleSortTest {

    @Test
    @DisplayName("sorts unsorted int array ascending")
    void sortsUnsortedArray() {
        int[] array = {5, 1, 4, 2, 8};
        BubbleSort.sort(array);
        assertArrayEquals(new int[] {1, 2, 4, 5, 8}, array);
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        int[] empty = {};
        BubbleSort.sort(empty);
        assertArrayEquals(new int[] {}, empty);

        int[] single = {42};
        BubbleSort.sort(single);
        assertArrayEquals(new int[] {42}, single);
    }

    @Test
    void handlesAlreadySortedReversedDuplicatesAndNegatives() {
        int[] sorted = {1, 2, 3, 4};
        BubbleSort.sort(sorted);
        assertArrayEquals(new int[] {1, 2, 3, 4}, sorted);

        int[] reversed = {4, 3, 2, 1};
        BubbleSort.sort(reversed);
        assertArrayEquals(new int[] {1, 2, 3, 4}, reversed);

        int[] mixed = {3, -1, 3, 0, -7, 3};
        BubbleSort.sort(mixed);
        assertArrayEquals(new int[] {-7, -1, 0, 3, 3, 3}, mixed);
    }

    @Test
    void matchesArraysSortOnRandomInput() {
        Random random = new Random(42);
        for (int run = 0; run < 100; run++) {
            int[] array = random.ints(random.nextInt(50), -1000, 1000).toArray();
            int[] expected = array.clone();
            Arrays.sort(expected);

            BubbleSort.sort(array);

            assertArrayEquals(expected, array);
        }
    }

    @Test
    void sortsObjectsWithComparatorAndIsStable() {
        record Account(String owner, int balance) { }

        Account a = new Account("A", 100);
        Account b = new Account("B", 50);
        Account c = new Account("C", 100);
        Account[] accounts = {a, b, c};

        BubbleSort.sort(accounts, Comparator.comparingInt(Account::balance));

        assertSame(b, accounts[0]);
        assertSame(a, accounts[1]); // a stays before c: stable sort
        assertSame(c, accounts[2]);
    }

    @Test
    void rejectsNullArguments() {
        assertThrows(NullPointerException.class, () -> BubbleSort.sort((int[]) null));
        assertThrows(NullPointerException.class,
                () -> BubbleSort.sort(new String[0], null));
    }
}
