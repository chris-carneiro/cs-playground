package io.days;

public class Day9 {

    // This is my first try to get green, it does not satisty the statement requirements. Just here as a log and for benchmark curiosity
    public static int removeDuplicatesFirstTry(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }
        int size = 1;
        int left = 0;
        int right = left + 1;
        while (left < array.length - 1) {
            if (array[left] == array[right]) {
                left = right;
            } else {
                left++;
                size++;
            }
            right++;
        }
        return size;
    }

    public static int removeDuplicates(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }
        int uniqueIndex = 0;
        int scanIndex = 1;

        while (scanIndex < array.length) {
            // if the values are equal we move onto the next,
            // the idea is to leave the uniqueIndex at the last position there was a unique value.
            if (array[uniqueIndex] == array[scanIndex]) {
                scanIndex++;
            } else {
                uniqueIndex++; // important to assign the value at the correct index
                array[uniqueIndex] = array[scanIndex];
            }
        }
        return uniqueIndex + 1; // Since we track the uniqueIndex position which is 0 based, we need to increment to get the count right!
    }

    public static int removeDuplicatesReview(int[] array) {
        if (array == null || array.length == 0) {
            return 0;
        }

        int uniqueIndex = 0;

        for (int scanIndex = 1; scanIndex < array.length; scanIndex++) {
            if (array[scanIndex] != array[uniqueIndex]) {
                // we increment the uniqueIndex value only when we found a unique value
                uniqueIndex++;
                // then we assign the value at scanIndex to the uniqueIndex slot in the array
                array[uniqueIndex] = array[scanIndex];
            }
        }
        return uniqueIndex + 1; // converting uniqueIndex to 1-based index then returning it
    }

// Oh it turns out my first try stands out as the most efficient solution :O
//    Benchmark(size)  Mode Cnt Score Error Units
//
//    DayNineBenchmark.removeDuplicates              10avgt   20 14.492 ±  0.787ns/op
//    DayNineBenchmark.removeDuplicates             100avgt   20 154.788 ±  3.913ns/op
//    DayNineBenchmark.removeDuplicates            1000avgt   20 1642.921 ± 64.922ns/op
//    DayNineBenchmark.removeDuplicates           10000avgt   20 15741.472 ± 81.749ns/op
//    DayNineBenchmark.removeDuplicatesFirstTry      10avgt   20 3.484 ±  0.072ns/op
//    DayNineBenchmark.removeDuplicatesFirstTry     100avgt   20 19.515 ±  0.145ns/op
//    DayNineBenchmark.removeDuplicatesFirstTry    1000avgt   20 186.735 ±  1.122ns/op
//    DayNineBenchmark.removeDuplicatesFirstTry   10000avgt   20 1786.846 ±  5.062ns/op
//    DayNineBenchmark.removeDuplicatesReview        10avgt   20 3.930 ±  0.022ns/op
//    DayNineBenchmark.removeDuplicatesReview       100avgt   20 19.867 ±  0.197ns/op
//    DayNineBenchmark.removeDuplicatesReview      1000avgt   20 187.014 ±  1.061ns/op
//    DayNineBenchmark.removeDuplicatesReview     10000avgt   20 1795.439 ± 18.227ns/op
}
