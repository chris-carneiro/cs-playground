package io.days;

public class Day2 {

    public static String reverse(String string) {
        char[] characters = string.toCharArray();
        char[] reversed = new char[characters.length];
        int j = 0;
        for (int i = characters.length - 1; i >= 0; i--, j++) {
            reversed[j] = characters[i];
        }
        return new String(reversed);
    }

    public static String reverseUsesStringBuilder(String string) {
        return new StringBuilder(string).reverse().toString();
    }

    public static String reverseInPlace(String string) {
        char[] characters = string.toCharArray();
        int left = 0;
        int right = characters.length - 1;

        while (left < right) {
            char temp = characters[left];
            characters[left] = characters[right];
            characters[right] = temp;

            left++;
            right--;
        }
        return new String(characters);
    }

}
