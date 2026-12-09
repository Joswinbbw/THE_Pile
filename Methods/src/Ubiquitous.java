import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

class Ubiquitous {
    final private static Random rand = new Random();

    // W3
    private static int calculate(int x, int y, int z) {
        int result = 0;

        if ((x * y * z) > 0) {
            result = (x + y) / z;
        }

        return result;
    }

    // W4
    private static String randomstr(int n) {
        char[] result = new char[n];

        for (int i = 0; i < n; i++) {
            result[i] = (char) (rand.nextInt(26) + 'a');
        }

        return String.valueOf(result);
    }

    // W6
    private static double[] buildArray(double x0, double x1, int n) {
        double[] result = new double[n];

        double xStep = (x1 - x0) / (n - 1);

        for (int i = 0; i < n; i++) {
            result[i] = x0 + (xStep * i);
        }

        return result;
    }

    // W7
    private static boolean isPalindrome(String word) {
        boolean result = true;
        char[] charWord = word
                .toLowerCase()
                .toCharArray();
        int wordLength = charWord.length;

        for (int i = 0; i < wordLength; i++) {
            if (charWord[i] != (charWord[(wordLength - i) - 1])) {
                result = false;
            }
        }

        return result;
    }

    private enum Genders {
        MALE,
        FEMALE,
        DIVERSE
    }

    private static float randomHeight(Genders gender) {
        final float MIN_HEIGHT = 1.50f;
        final float MAX_HEIGHT_MALE = 2.00f;
        final float MAX_HEIGHT_FEMALE = 1.80f;
        final float MAX_HEIGHT_DIVERSE = 2.20f;

        float maxHeight = switch (gender) {
            case MALE -> MAX_HEIGHT_MALE;
            case FEMALE -> MAX_HEIGHT_FEMALE;
            case DIVERSE -> MAX_HEIGHT_DIVERSE;
        };

        return ThreadLocalRandom.current().nextFloat(MIN_HEIGHT, maxHeight);
    }

    public static void main(String[] args) {
        int x, y, z;
        int n;
        double x0, x1;

        x = rand.nextInt(100);
        y = rand.nextInt(100);
        z = rand.nextInt(100);

        n = 5;

        x0 = rand.nextDouble(0, 5);
        x1 = rand.nextDouble(6,10);

        // W3 Out
        System.out.println(calculate(x, y, z));
        // W4 Out
        System.out.println(randomstr(n));
        // W6 Out
        System.out.println(Arrays.toString(buildArray(x0, x1, n)));
        System.out.printf("%f | %f\n", x0, x1);
        // W7 Out
        System.out.println(isPalindrome("ababa"));
        System.out.println(isPalindrome("dfgsdh"));
        // W8 Out
        System.out.printf("%.2fm\n", randomHeight(Genders.MALE));
        System.out.printf("%.2fm\n", randomHeight(Genders.FEMALE));
        System.out.printf("%.2fm\n", randomHeight(Genders.DIVERSE));
    }
}
