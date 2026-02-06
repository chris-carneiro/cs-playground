package io.days;

import static io.days.Day13.isValidNaturalOrderUnusual;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Day13Test {

    @Test
    void testValidParentheses() {
        // GIVEN
        String input = "()";
        String input2 = "()[]{}";
        String input5 = "{[]}";
        String input6 = "{()[()]}";


        String input3 = "(]";
        String input4 = "([)]";
        String empty = "";

        // WHEN
        // THEN

        // true
        assertFalse(isValidNaturalOrderUnusual(")("));

        assertFalse(isValidNaturalOrderUnusual("[(])"));
        assertFalse(isValidNaturalOrderUnusual("{(})"));

        // Multiple closing brackets with no openings
        assertFalse(isValidNaturalOrderUnusual("))"));
        assertFalse(isValidNaturalOrderUnusual("]]"));

        // Mixture of valid and invalid
        assertFalse(isValidNaturalOrderUnusual("()[]][{"));

        // Alternating open and close but incorrect pairs
        assertFalse(isValidNaturalOrderUnusual("[(])"));

        // Only opening brackets
        assertFalse(isValidNaturalOrderUnusual("((("));

        assertFalse(isValidNaturalOrderUnusual("([)]"));
        assertFalse(isValidNaturalOrderUnusual(")"));
        assertFalse(isValidNaturalOrderUnusual("([)]"));
        assertFalse(isValidNaturalOrderUnusual("()]["));

        assertTrue(isValidNaturalOrderUnusual(input));
        assertTrue(isValidNaturalOrderUnusual(input2));
        assertTrue(isValidNaturalOrderUnusual(input5));
        assertTrue(isValidNaturalOrderUnusual(input6));

        assertFalse(isValidNaturalOrderUnusual(input3));
        assertFalse(isValidNaturalOrderUnusual(input4));
        assertFalse(isValidNaturalOrderUnusual(empty));
        assertFalse(isValidNaturalOrderUnusual(null));
    }

}