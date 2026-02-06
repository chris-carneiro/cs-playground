package io.days;

public class Day8 {
    public static boolean hasPairForTargetSumBruteForce(int[] array, int targetSum) {
        for (int i = 0; i < array.length; i++) {
            for (int j = array.length - 1; j > 0; j--) {
                if (array[i] + array[j] == targetSum) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean hasPairForTargetSum(int[] array, int targetSum) {
        if (array == null || array.length == 0) {
            return false;
        }
        int left = 0;
        int right = array.length - 1;

        // Log to myself: I didn't notice the optimization left < right
//        while (left != array.length - 1 && right != 0) {
        while (left < right) {
            int current = array[left] + array[right];
            if (current == targetSum) {
                return true;
            } else {
                if (current < targetSum) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return false;
    }


//    Benchmark(size)  Mode Cnt Score Error Units
//
//    DayEightBenchmark.hasPairTargetSumBruteForce       10avgt   20 30.885 ±      0.266ns/op
//    DayEightBenchmark.hasPairTargetSumBruteForce      100avgt   20 2083.808 ±     21.174ns/op
//    DayEightBenchmark.hasPairTargetSumBruteForce     1000avgt   20 203246.615 ±    983.433ns/op
//    DayEightBenchmark.hasPairTargetSumBruteForce    10000avgt   20 20073300.158 ± 368146.278ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers      10avgt   20 9.181 ±      0.082ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers     100avgt   20 91.185 ±      1.122ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers    1000avgt   20 912.082 ±     17.879ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers   10000avgt   20 12411.173 ±   1158.910ns/op

    /**  For this one I forgot to sort the input arrays ^^' */
//    Benchmark(size)  Mode Cnt Score Error Units
//
//    DayEightBenchmark.hasPairTargetSumBruteForce       10avgt   20 31.753 ±      0.452ns/op
//    DayEightBenchmark.hasPairTargetSumBruteForce      100avgt   20 2129.363 ±     15.787ns/op
//    DayEightBenchmark.hasPairTargetSumBruteForce     1000avgt   20 209034.137 ±   1660.582ns/op
//    DayEightBenchmark.hasPairTargetSumBruteForce    10000avgt   20 20401702.829 ± 191595.110ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers      10avgt   20 7.491 ±      2.232ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers     100avgt   20 88.136 ±      3.616ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers    1000avgt   20 855.275 ±     12.721ns/op
//    DayEightBenchmark.hasPairTargetSumTwoPointers   10000avgt   20 16239.639 ±   4597.004ns/op
}
