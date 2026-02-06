package io.days;

import java.util.ArrayList;
import java.util.List;

public class Day5 {

    public static List<String> fizzBuzzing(int n) {
        List<String> result = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }
        return result;
    }

    public static boolean isPalindrome(String input) {
        var sanitizedInput = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sanitizedInput.append(c);
            }
        }

        input = sanitizedInput.toString().toLowerCase();
        int j = input.length() - 1;
        for (int i = 0; i < input.length(); i++, j--) {
            if (input.charAt(i) != input.charAt(j)) {
//                System.out.println(input.charAt(i) + " " + input.charAt(j));
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindromeOptimized(String input) {
        var sanitizedInput = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sanitizedInput.append(c);
            }
        }

        input = sanitizedInput.toString().toLowerCase();
        int length = input.length();
        for (int i = 0; i < length / 2; i++) {
            if (input.charAt(i) != input.charAt(length - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be positive");
        }

        if (n > 20) {
            throw new UnsupportedOperationException("n must be less than 21");
        }
        long result = 1;

        if (n <= 1) {
            return result;
        } else {
            for (int i = n; i > 0; i--) {
                result *= i;
            }
        }
        return result;
    }

    public static long factorialOpti(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be positive");
        }
        if (n > 20) {
            throw new UnsupportedOperationException("n must be less than 21");
        }

        long result = 1;
        for (int i = 2; i <= n; i++) {  // Start from 2 since multiplying by 1 doesn't change result
            result *= i;
        }
        return result;
    }


//    Benchmark                       (n)  Mode  Cnt  Score   Error  Units
//    DayFiveBenchmark.factorial        0  avgt   20  0.565 ± 0.024  ns/op
//    DayFiveBenchmark.factorial        5  avgt   20  1.957 ± 0.013  ns/op
//    DayFiveBenchmark.factorial       10  avgt   20  3.009 ± 0.010  ns/op
//    DayFiveBenchmark.factorial       15  avgt   20  4.266 ± 0.043  ns/op
//    DayFiveBenchmark.factorial       20  avgt   20  5.696 ± 0.047  ns/op
//    DayFiveBenchmark.factorialOpti    0  avgt   20  0.571 ± 0.033  ns/op
//    DayFiveBenchmark.factorialOpti    5  avgt   20  2.510 ± 0.017  ns/op
//    DayFiveBenchmark.factorialOpti   10  avgt   20  2.423 ± 0.017  ns/op
//    DayFiveBenchmark.factorialOpti   15  avgt   20  3.414 ± 0.027  ns/op
//    DayFiveBenchmark.factorialOpti   20  avgt   20  4.643 ± 0.038  ns/op

}
