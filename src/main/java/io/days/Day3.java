package io.days;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class Day3 {


    public static Map<Integer, Integer> unsafeHashMap(int poolSize, final int taskCount, final int operationsPerTask) throws InterruptedException {
        final HashMap<Integer, Integer> emptyMap = new HashMap<>();
        return runExecutor(poolSize, taskCount, operationsPerTask, emptyMap, fillMap());
    }

    public static void unsafeHashMapCorruption(int poolSize, final int taskCount, final int operationsPerTask, AtomicBoolean exceptionCaught) throws InterruptedException {
        final HashMap<Integer, Integer> emptyMap = new HashMap<>();
        runExecutor(poolSize, taskCount, operationsPerTask, emptyMap, corruptMap(exceptionCaught));
    }

    public static Map<Integer, Integer> safeConccurentHashMap(int poolSize, int taskCount, int operationsPerTask) throws InterruptedException {
        final Map<Integer, Integer> map = new ConcurrentHashMap<>();
        return runExecutor(poolSize, taskCount, operationsPerTask, map, fillMap());
    }


    private static Map<Integer, Integer> runExecutor(int poolSize, int taskCount, int operationsPerTask, Map<Integer, Integer> map, TriConsumer<Map<Integer, Integer>, Integer, Integer> operation) throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(poolSize);
        CountDownLatch countDownLatch = new CountDownLatch(taskCount);
        long startTime = System.currentTimeMillis();

        try {
            for (int i = 0; i < taskCount; i++) {
                final int taskNum = i;
                executorService.submit(() -> {
                    try {
                        operation.accept(map, taskNum, operationsPerTask);
                    } finally {
                        countDownLatch.countDown();
                    }
                });
            }
            boolean completed = countDownLatch.await(30, TimeUnit.SECONDS);
            if (!completed) {
                System.err.println("Warning: Timed out waiting for tasks to complete");
            }

            long endTime = System.currentTimeMillis();
//        System.out.println("Time taken: " + (endTime - startTime) + "ms");
//        System.out.println("Actual size: " + map.size());
            return map;
        } finally {
            executorService.shutdown();
        }
    }

    private static TriConsumer<Map<Integer, Integer>, Integer, Integer> fillMap() {
        return (map, taskNum, opsPerTask) -> {
            for (int j = 0; j < opsPerTask; j++) {
                int key = taskNum * opsPerTask + j;
                map.put(key, key);
            }
        };
    }

    private static TriConsumer<Map<Integer, Integer>, Integer, Integer> corruptMap(final AtomicBoolean exceptionCaught) {
        return (map, taskNum, opsPerTask) -> {
            for (int j = 0; j < opsPerTask && !exceptionCaught.get(); j++) {
                int bucketIndex = j % 8;
                int key = bucketIndex * 16; // Target same buckets

                try {
                    map.put(key, taskNum);
                    // Put several entries into same bucket to force tree conversion
                    for (int k = 0; k < 8; k++) {
                        map.put(key + (k * 16), taskNum);
                    }
                    map.get(key);
                    map.remove(key);
                } catch (ClassCastException e) {
                    System.out.println("Caught ClassCastException: " + e.getMessage());
                    exceptionCaught.set(true);
                }
            }
        };
    }

    public static Map<Character, Integer> mapCharactersOccurrences(String common) {
        Objects.requireNonNull(common);

        Map<Character, Integer> occurrences = new HashMap<>();
        for (int i = 0; i < common.length(); i++) {
            Integer value = occurrences.getOrDefault(common.charAt(i), 0);
            occurrences.put(common.charAt(i), ++value);
        }

        return occurrences;
    }

    public static Character firstNonRepeatingCharacterIn(String dummyString) {
        Map<Character, Integer> occurrences = mapCharactersOccurrences(dummyString);

        for (int i = 0; i < dummyString.length(); i++) {
            char currentChar = dummyString.charAt(i);
            if (occurrences.get(currentChar) == 1) {
                return currentChar;
            }
        }
        return null;
    }

    @FunctionalInterface
    interface TriConsumer<T, U, V> {
        void accept(T t, U u, V v);
    }
}
