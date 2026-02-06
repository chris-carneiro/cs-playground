package io.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class Day9Test {


    @Test
    void testRemoveDuplicatesFirtTry() {
        // GIVEN
        int[] positiveElements = {0, 1, 2, 3, 3, 4, 6, 19, 34};
        int[] negativeElements = {-19, -19, -2, 1, 3, 4, 6, 34};

        // edge cases
        int[] emptyArray = {};
        int[] nullArray = null;
        int[] onlyOneValue = {0, 0, 0, 0, 0, 0, 0};
        int[] noDuplicates = {-19, -2, 1, 2, 3, 4, 6, 19, 34};
        int[] multipleDuplicates = {2, 4, 6, 6, 8, 9, 10, 12, 14, 14, 22, 24, 34, 36, 36, 45, 67};

        // WHEN

        // THEN
        assertEquals(8, Day9.removeDuplicatesFirstTry(positiveElements));
        assertEquals(7, Day9.removeDuplicatesFirstTry(negativeElements));

        assertEquals(0, Day9.removeDuplicatesFirstTry(emptyArray));
        assertEquals(0, Day9.removeDuplicatesFirstTry(nullArray));
        assertEquals(noDuplicates.length, Day9.removeDuplicatesFirstTry(noDuplicates));
        assertEquals(14, Day9.removeDuplicatesFirstTry(multipleDuplicates));
        assertEquals(1, Day9.removeDuplicatesFirstTry(onlyOneValue));
    }

    @Test
    void testRemoveDuplicates() {
        // GIVEN
        int[] positiveElements = {0, 1, 2, 3, 3, 4, 6, 19, 34};
        int[] negativeElements = {-19, -19, -2, 1, 3, 4, 6, 34};

        // edge cases
        int[] emptyArray = {};
        int[] nullArray = null;
        int[] onlyOneValue = {0, 0, 0, 0, 0, 0, 0};
        int[] noDuplicates = {-19, -2, 1, 2, 3, 4, 6, 19, 34};
        int[] multipleDuplicates = {2, 4, 6, 6, 8, 9, 10, 12, 14, 14, 22, 24, 34, 36, 36, 45, 67};

        // WHEN

        // THEN
        assertEquals(8, Day9.removeDuplicates(positiveElements));
        assertEquals(7, Day9.removeDuplicates(negativeElements));

        assertEquals(0, Day9.removeDuplicates(emptyArray));
        assertEquals(0, Day9.removeDuplicates(nullArray));
        assertEquals(noDuplicates.length, Day9.removeDuplicates(noDuplicates));
        assertEquals(14, Day9.removeDuplicates(multipleDuplicates));
        assertEquals(1, Day9.removeDuplicates(onlyOneValue));
    }


    @Test
    void testRemoveDuplicatesReview() {
        // GIVEN
        int[] positiveElements = {0, 1, 2, 3, 3, 4, 6, 19, 34};
        int[] negativeElements = {-19, -19, -2, 1, 3, 4, 6, 34};

        // edge cases
        int[] emptyArray = {};
        int[] nullArray = null;
        int[] onlyOneValue = {0, 0, 0, 0, 0, 0, 0};
        int[] noDuplicates = {-19, -2, 1, 2, 3, 4, 6, 19, 34};
        int[] multipleDuplicates = {2, 4, 6, 6, 8, 9, 10, 12, 14, 14, 22, 24, 34, 36, 36, 45, 67};

        // WHEN

        // THEN
        assertEquals(8, Day9.removeDuplicatesReview(positiveElements));
        assertEquals(7, Day9.removeDuplicatesReview(negativeElements));

        assertEquals(0, Day9.removeDuplicatesReview(emptyArray));
        assertEquals(0, Day9.removeDuplicatesReview(nullArray));
        assertEquals(noDuplicates.length, Day9.removeDuplicatesReview(noDuplicates));
        assertEquals(14, Day9.removeDuplicatesReview(multipleDuplicates));
        assertEquals(1, Day9.removeDuplicatesReview(onlyOneValue));
    }

    @Test
    void testRemoveDuplicatesEdgeCases() {
        // Case 1: Potential out-of-bounds error
        int[] lastElementUnique = {1, 2, 2, 2, 3};
        assertEquals(3, Day9.removeDuplicatesFirstTry(lastElementUnique));

        // Case 2: Single element array
        int[] singleElement = {42};
        assertEquals(1, Day9.removeDuplicatesFirstTry(singleElement));

        // Case 3: Arrays with complex duplicate patterns
        int[] complexDuplicates = {1, 1, 2, 3, 3, 3, 4, 4, 5, 5, 5, 5, 6};
        assertEquals(6, Day9.removeDuplicatesFirstTry(complexDuplicates));

        // Case 4: All same elements
        int[] allSame = {7, 7, 7, 7, 7};
        assertEquals(1, Day9.removeDuplicatesFirstTry(allSame));

        // Case 5: Duplicates at the beginning and end
        int[] duplicatesAtEnds = {3, 3, 4, 5, 6, 6};
        assertEquals(4, Day9.removeDuplicatesFirstTry(duplicatesAtEnds));

        // Case 6: Alternating duplicates
        int[] alternating = {1, 1, 2, 2, 3, 3, 4, 4, 4};
        assertEquals(4, Day9.removeDuplicatesFirstTry(alternating));
    }
}
