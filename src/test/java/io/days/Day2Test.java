package io.days;

import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class Day2Test {

    @ParameterizedTest
    @MethodSource("reserveInputExpected")
    void testReverseString(String input, String expected) {
        // GIVEN
        // WHEN
        String result = Day2.reverseUsesStringBuilder(input);

        // THEN
        Assertions.assertEquals(expected, result);
    }

    private static Stream<Arguments> reserveInputExpected() {
        return Stream.of(
                Arguments.of("abcde", "edcba"),
                Arguments.of(" ", " "),
                Arguments.of("fr%&^*#j ", " j#*^&%rf")
        );
    }

}