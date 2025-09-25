package Task_3;

import java.security.SecureRandom;

public class PasswordGenerator {
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%^&*()-_=+[]{};:,.<>/?";
    private static final String ALL = UPPER + LOWER + DIGITS + SPECIAL;
    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generatePassword(int length) {
        char[] pwd = new char[length];
        int pos = 0;

        pwd[pos++] = randomChar(UPPER);
        pwd[pos++] = randomChar(LOWER);
        pwd[pos++] = randomChar(DIGITS);
        pwd[pos++] = randomChar(SPECIAL);
        for (; pos < length; pos++) {
            pwd[pos] = randomChar(ALL);
        }
        shuffleInPlace(pwd);

        return new String(pwd);
    }

    private static char randomChar(String source) {
        int idx = RANDOM.nextInt(source.length());
        return source.charAt(idx);
    }

    private static void shuffleInPlace(char[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            char tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
        }
    }

}
