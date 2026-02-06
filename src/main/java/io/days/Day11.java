package io.days;

import io.days.lib.tree.SinglyLinkedList;

public class Day11 {


    public static SinglyLinkedList.Node findMiddleNode(SinglyLinkedList list) {
        if (list == null) {
            return null;
        }
        return list.middle();
    }

    public static SinglyLinkedList.Node findMiddleNodeSlowFast(SinglyLinkedList list) {
        if (list == null) {
            return null;
        }
        return list.middleSlowFast();
    }

    public static boolean hasCycle(SinglyLinkedList list) {
        return list.hasCycle();
    }


//    Benchmark(size)  Mode Cnt Score Error Units
//
//    Day11Benchmark.findMiddle              10avgt   20 5.900 ±   0.073ns/op
//    Day11Benchmark.findMiddle             100avgt   20 134.676 ±   0.778ns/op
//    Day11Benchmark.findMiddle            1000avgt   20 2302.528 ±  16.921ns/op
//    Day11Benchmark.findMiddle           10000avgt   20 23836.317 ± 100.761ns/op
//    Day11Benchmark.findMiddleSlowFast      10avgt   20 4.461 ±   0.046ns/op
//    Day11Benchmark.findMiddleSlowFast     100avgt   20 99.637 ±   0.756ns/op
//    Day11Benchmark.findMiddleSlowFast    1000avgt   20 1591.618 ±  28.705ns/op
//    Day11Benchmark.findMiddleSlowFast   10000avgt   20 16112.542 ±  96.454ns/op
}
