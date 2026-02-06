package io.days;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class Day3Test {

    @Test
    void testUnsafeHashmap() throws InterruptedException {
        // GIVEN
        int threadCount = 100;
        int opPerThread = 1000;

        // WHEN
        var resultMap = Day3.unsafeHashMap(16, threadCount, opPerThread);

        // THEN
        int expectedSize = threadCount * opPerThread;
        assertNotEquals(expectedSize, resultMap.size());
    }


    /**
     * This occurs when one thread thinks the bucket contains TreeNodes (because the conversion started)
     * but the data structure isn't fully converted yet,
     * leading to an attempt to cast a regular Node to a TreeNode
     */
    @ParameterizedTest
    @MethodSource("corruptionTestParameters")
    void testUnsafeHashMapBucketCorruption(int poolSize, int taskCount, int opsPerTask) throws InterruptedException {
        // Try multiple times to catch the race condition
        boolean exceptionEverCaught = false;

        for (int attempt = 0; !exceptionEverCaught; attempt++) {
            System.out.println("Attempt " + (attempt + 1) + " to reproduce HashMap corruption");

            AtomicBoolean exceptionCaught = new AtomicBoolean(false);
            Day3.unsafeHashMapCorruption(poolSize, taskCount, opsPerTask, exceptionCaught);

            if (exceptionCaught.get()) {
                exceptionEverCaught = true;
                System.out.println("Successfully caught ClassCastException on attempt " + (attempt + 1));
            }
        }

        assertTrue(exceptionEverCaught, "Should have caught ClassCastException in at least one attempt");
    }

    static Stream<Arguments> corruptionTestParameters() {
        return Stream.of(
//                Arguments.of(3, 10, 100), too slow to raise
                Arguments.of(4, 100, 2000) // good average
        );
    }

    @Test
    void testSafeConcurrentHashMap() throws InterruptedException {
        // GIVEN
        int threadCount = 10;
        int opPerThread = 1000;

        // WHEN
        var resultMap = Day3.safeConccurentHashMap(16, threadCount, opPerThread);

        // THEN
        int expectedSize = threadCount * opPerThread;
        assertEquals(expectedSize, resultMap.size());
    }

    @Test
    void testCountOccurrences() {
        // GIVEN
        String common = "aaajjjeeeoo3";

        // WHEN
        Map<Character, Integer> characterIntegerMap = Day3.mapCharactersOccurrences(common);

        // THEN
        Map<Character, Integer> expected = Map.of('a', 3, 'j', 3, 'e', 3, 'o', 2, '3', 1);
        Assertions.assertEquals(expected, characterIntegerMap);
    }

    @ParameterizedTest
    @MethodSource("expectedFirstNonRepeatingCharacter")
    void testFirstNonRepeatingCharacter(String input, Character expected) {
        // GIVEN
        // WHEN
        Character result = Day3.firstNonRepeatingCharacterIn(input);

        // THEN
        Assertions.assertEquals(expected, result);
    }


    private static Stream<Arguments> expectedFirstNonRepeatingCharacter() {
        return Stream.of(
                Arguments.of("aaabcae", 'b'),
                Arguments.of(" ", " "),
                Arguments.of(" rrtett54h fdh5efdsk  3567 ", '4'),
                Arguments.of("ffffffff", null),
                Arguments.of("  ", null)
        );
    }

}