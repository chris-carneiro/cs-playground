package io.days;

import static io.days.Day1.SEQUENCE;

import java.util.Arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day1Test {


    @Test
    void testArraysIntDefaultValues() {
        // GIVEN
        int numbers[] = new int[5];

        // WHEN

        // THEN
        int[] expected = {0, 0, 0, 0, 0};
        Assertions.assertArrayEquals(numbers, expected);
    }

    @Test
    void testStringArrayDefaultValues() {
        // GIVEN
        String[] names = new String[5];

        // WHEN

        // THEN
        String[] expected = {null, null, null, null, null};
        Assertions.assertArrayEquals(names, expected);
    }

    @Test
    void testArraysDefaultSort() {
        // GIVEN
        int[] number = {65, 3, 36, 7, 33, 7};

        // WHEN
        Arrays.sort(number);

        // THEN
        int[] expected = {3, 7, 7, 33, 36, 65};
        Assertions.assertArrayEquals(number, expected);
    }

    @Test
    void testArraysStringSort() {
        // GIVEN
        String[] names = {"baob", "Alice", "alice", "baon", "fon"};

        // WHEN
        Arrays.sort(names);

        // THEN
        String[] expected = {"Alice", "alice", "baob", "baon", "fon"};
        Assertions.assertArrayEquals(names, expected);
    }

    @Test
    void testBinarySearchUnsortedArray() {
        // GIVEN
        int[] numbers = {4, 5, 6, 1, 3, 7, 8, 9};

        // WHEN
        int result = Arrays.binarySearch(numbers, 8);

        // THEN
        Assertions.assertEquals(6, result);
    }

    @Test
    void testBinarySearchDuplicateValueMiddle() {
        // GIVEN
        int[] numbers = {1, 1, 1, 1, 1, 1, 7, 8, 9};

        // WHEN
        int result = Arrays.binarySearch(numbers, 1);

        // THEN
        //Finds the first occurrence from the middle
        Assertions.assertEquals(4, result);
    }


    @Test
    void testBinarySearchDuplicateValueLeft() {
        // GIVEN
        int[] numbers = {3, 1, 1, 7, 5, 1, 7, 8, 9};

        // WHEN
        int result = Arrays.binarySearch(numbers, 1);

        // THEN
        //Finds the first occurrence from the middle
        Assertions.assertEquals(1, result);
    }

    @Test
    void testBinarySearchDuplicateUnsortedRightNotFound() {
        // GIVEN
        int[] numbers = {3, 5, 14, 12, 5, 1, 1, 1, 9};

        // WHEN
        int result = Arrays.binarySearch(numbers, 1);

        // THEN
        //Not found because
        Assertions.assertEquals(-1, result);
    }

    @Test
    void testBinarySearchDuplicateSorted() {
        // GIVEN
        int[] numbers = {3, 5, 14, 12, 1, 1, 1, 1, 1};
        Arrays.sort(numbers); // {1,1,1,1,1,3,5,12,14}

        int[] numbers2 = {3, 5, 14, 12, 1, 1, 1, 1};
        Arrays.sort(numbers); // {1,1,1,1,3,5,12,14}


        // WHEN
        int result = Arrays.binarySearch(numbers, 1);
        int result2 = Arrays.binarySearch(numbers2, 1);

        // THEN
        //Finds the 1 in the middle
        Assertions.assertEquals(4, result);
        //Not found dunno why
        Assertions.assertEquals(-1, result2);
    }

    @Test
    void testBinarySearchSortedKeyLast() {
        // GIVEN
        int[] numbers = {3, 5, 14, 12, 1, 1, 1, 1, 1};
        Arrays.sort(numbers); // {1,1,1,1,1,3,5,12,14}

        // WHEN
        int result = Arrays.binarySearch(numbers, 14);

        // THEN
        Assertions.assertEquals(numbers.length - 1, result);
    }

    @Test
    void testMaxValueInArray() {
        // GIVEN

        // WHEN
        var result = Day1.max(SEQUENCE);

        // THEN
        Assertions.assertEquals(236456543, result);
    }

    @Test
    void testMaxValueInArrayBasic() {
        // GIVEN

        // WHEN
        var result = Day1.maxBasic(SEQUENCE);

        // THEN
        Assertions.assertEquals(236456543, result);
    }



    @Test
    void testMaxValueInArrayBasicOptimized() {
        // GIVEN

        // WHEN
        var result = Day1.maxBasicOpti(SEQUENCE);

        // THEN
        Assertions.assertEquals(236456543, result);
    }
}
