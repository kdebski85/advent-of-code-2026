package pl.krzysztofdebski.utils;

import java.util.Arrays;

public class ArrayUtils {

    public static String toString(final char[][] array) {
        StringBuilder stringBuilder = new StringBuilder();
        for (char[] chars : array) {
            for (char aChar : chars) {
                stringBuilder.append(aChar);
            }
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    public static String toString(final boolean[][] array) {
        StringBuilder stringBuilder = new StringBuilder();
        for (boolean[] chars : array) {
            for (boolean aChar : chars) {
                stringBuilder.append(aChar ? '1' : '0');
            }
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    public static char[][] addBorder(char[][] array, char border) {
        char[][] chars = new char[array.length + 2][];
        for (int i = 1; i < array.length + 1; i++) {
            chars[i] = new char[array[i - 1].length + 2];
            System.arraycopy(array[i - 1], 0, chars[i], 1, array[i - 1].length);
        }
        chars[0] = new char[array[0].length + 2];
        Arrays.fill(chars[0], border);
        chars[chars.length - 1] = new char[array[array.length - 1].length + 2];
        Arrays.fill(chars[chars.length - 1], border);

        for (int y = 1; y < chars.length - 1; y++) {
            chars[y][0] = border;
            chars[y][chars[y].length - 1] = border;
        }
        return chars;
    }

}
