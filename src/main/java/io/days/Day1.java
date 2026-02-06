package io.days;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class Day1 {

    protected static final int[] SEQUENCE = {34, 43, 22, 66, 3, 634, 67, 7643, 236456543, 25, 6345, 6244, 20};

    //find the max value in an array
    public static int max(int[] sequence) {
        if (Objects.isNull(sequence) || sequence.length == 0) {
            throw new IllegalArgumentException("Empty array not allowed");
        }
        final AtomicInteger max = new AtomicInteger(Integer.MIN_VALUE);
        Arrays.stream(sequence).forEach(value -> {
            if (value > max.intValue()) {
                max.getAndSet(value);
            }
        });
        return max.intValue();
    }

    public static int maxBasic(int[] sequence) {
        if (Objects.isNull(sequence) || sequence.length == 0) {
            throw new IllegalArgumentException("Empty array not allowed");
        }
        int max = Integer.MIN_VALUE;
        for (int value = 0; value < sequence.length; value++) {
            int current = sequence[value];
            if (max < current) {
                max = current;
            }
        }
        return max;
    }

    public static int maxBasicOpti(int[] sequence) {
        if (Objects.isNull(sequence) || sequence.length == 0) {
            throw new IllegalArgumentException("Empty array not allowed");
        }
        int max = sequence[0];
        for (int value = 0; value < sequence.length; value++) {
            if (max < sequence[value]) {
                max = sequence[value];
            }
        }
        return max;
    }
}
