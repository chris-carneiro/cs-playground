package io.days;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day8Test {

    @Test
    void testHasPairsForTargetSumBruteForce() {
        // GIVEN
        int[] positiveTarget = {0, 1, 2, 3, 4, 6, 19, 34};
        int[] nilTarget = {-19, -2, 1, 2, 3, 4, 6, 19, 34};

        int[] emptyArray = {};
        int[] duplicateElements = {1, 2, 3, 3, 4, 6, 19, 34};
        int[] negativeElements = {-19, -2, 1, 3, 4, 6, 34};
        int[] noTarget = {2, 6, 8, 9, 14};
        int[] multiplePairs = {2, 4, 6, 8, 9, 10, 12, 14, 22, 24, 34, 36, 45, 67};


        // WHEN

        // THEN
        Assertions.assertTrue(Day8.hasPairForTargetSumBruteForce(positiveTarget, 20));
        Assertions.assertTrue(Day8.hasPairForTargetSumBruteForce(nilTarget, 0));

        // edge cases
        Assertions.assertFalse(Day8.hasPairForTargetSumBruteForce(emptyArray, 207));
        Assertions.assertTrue(Day8.hasPairForTargetSumBruteForce(duplicateElements, 6));
        Assertions.assertTrue(Day8.hasPairForTargetSumBruteForce(negativeElements, -21));
        Assertions.assertFalse(Day8.hasPairForTargetSumBruteForce(noTarget, -14));
        Assertions.assertTrue(Day8.hasPairForTargetSumBruteForce(multiplePairs, 58));
    }

    @Test
    void testHasPairForTargetSum() {
        // GIVEN
        int[] positiveTarget = {0, 1, 2, 3, 4, 6, 19, 34};
        int[] nilTarget = {-19, -2, 1, 2, 3, 4, 6, 19, 34};

        int[] emptyArray = {};
        int[] duplicateElements = {1, 2, 3, 3, 4, 6, 19, 34};
        int[] negativeElements = {-19, -2, 1, 3, 4, 6, 34};
        int[] noTarget = {2, 6, 8, 9, 14};
        int[] multiplePairs = {2, 4, 6, 8, 9, 10, 12, 14, 22, 24, 34, 36, 45, 67};

        // WHEN

        // THEN
        Assertions.assertTrue(Day8.hasPairForTargetSum(positiveTarget, 20));
        Assertions.assertTrue(Day8.hasPairForTargetSum(nilTarget, 0));

        // edge cases
        Assertions.assertFalse(Day8.hasPairForTargetSum(emptyArray, 207));
        Assertions.assertTrue(Day8.hasPairForTargetSum(duplicateElements, 6));
        Assertions.assertTrue(Day8.hasPairForTargetSum(negativeElements, -21));
        Assertions.assertFalse(Day8.hasPairForTargetSum(noTarget, -14));
        Assertions.assertTrue(Day8.hasPairForTargetSum(multiplePairs, 58));
    }

}