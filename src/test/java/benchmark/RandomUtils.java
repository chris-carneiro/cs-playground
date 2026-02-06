package benchmark;

import java.util.Random;

public final class RandomUtils {

    private static final Random RANDOM = new Random();
    private static final Random randomWithSeed = new Random(42);


    private RandomUtils() {
    }

    public static String generateString(int length, String charSet) {

        StringBuilder sb = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(charSet.length());
            sb.append(charSet.charAt(index));
        }
        return sb.toString();
    }

    // Random array generation
    public static int[] generateArray(int size) {
        return generateArray(size, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public static int[] generateArray(int size, int origin, int upperBound) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = randomWithSeed.nextInt(origin, upperBound);
        }
        return array;
    }

    public static int randomInteger() {

        return RANDOM.nextInt();
    }
}