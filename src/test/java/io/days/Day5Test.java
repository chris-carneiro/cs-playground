package io.days;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day5Test {

    @Test
    void testFizzBuzz() {
        // GIVEN
        int n = 15;

        // WHEN
        List<String> result = Day5.fizzBuzzing(n);

        // THEN
        List<String> expected = List.of(
                "1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8",
                "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz"
        );
        Assertions.assertEquals(expected, result);
    }


    @Test
    void testIsPalindrome() {
        // Basic Palindromes
        Assertions.assertTrue(Day5.isPalindrome("racecar"));
        Assertions.assertTrue(Day5.isPalindrome("level"));

        Assertions.assertTrue(Day5.isPalindrome("Racecar")); // Case insensitivity

        Assertions.assertTrue(Day5.isPalindrome("A man, a plan, a canal, Panama"));

        Assertions.assertFalse(Day5.isPalindrome("hello"));
        Assertions.assertFalse(Day5.isPalindrome("algorithm"));

        // Edge cases
        Assertions.assertTrue(Day5.isPalindrome(""));
        Assertions.assertTrue(Day5.isPalindrome("a"));
        Assertions.assertTrue(Day5.isPalindrome("&"));
        Assertions.assertTrue(Day5.isPalindrome("...,..")); // Handle only alphanumeric
    }

    @Test
    void testIsPalindromeOptimized() {
        // Basic Palindromes
        Assertions.assertTrue(Day5.isPalindromeOptimized("racecar"));
        Assertions.assertTrue(Day5.isPalindromeOptimized("level"));

        Assertions.assertTrue(Day5.isPalindromeOptimized("Racecar")); // Case insensitivity

        Assertions.assertTrue(Day5.isPalindromeOptimized("A man, a plan, a canal, Panama"));

        Assertions.assertFalse(Day5.isPalindromeOptimized("hello"));
        Assertions.assertFalse(Day5.isPalindromeOptimized("algorithm"));

        // Edge cases
        Assertions.assertTrue(Day5.isPalindromeOptimized(""));
        Assertions.assertTrue(Day5.isPalindromeOptimized("a"));
        Assertions.assertTrue(Day5.isPalindromeOptimized("&"));
        Assertions.assertTrue(Day5.isPalindromeOptimized("...,..")); // Handle only alphanumeric
    }

    @Test
    void testFactorial() {
        // GIVEN

        // WHEN

        // THEN
        Assertions.assertEquals(1, Day5.factorial(0));
        Assertions.assertEquals(1, Day5.factorial(1));

        Assertions.assertEquals(2, Day5.factorial(2));
        Assertions.assertEquals(3628800, Day5.factorial(10));
        Assertions.assertEquals(1307674368000L, Day5.factorial(15));
        Assertions.assertEquals(2432902008176640000L, Day5.factorial(20));


        Assertions.assertThrows(IllegalArgumentException.class, () -> Day5.factorial(-1));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> Day5.factorial(21));

    }
}