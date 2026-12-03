package pl.krzysztofdebski.task3;

import java.nio.file.Path;

import static pl.krzysztofdebski.utils.Utils.readTwoDimensionsCharArray;

public class Task3b {

    static void main() {
        long result = 0;

        char[][] chars = readTwoDimensionsCharArray(Path.of("src/main/resources/task3/3-t.input"));
        int length = chars.length;

        for (int i = 0; i < length - 1; i++) {
            for (int j = 0; j < length - 1; j++) {
                if (chars[i][j] == '#') {
                    for (int k = 1; k < length - j; k++) {
                        for (int l = 0; l <= i; l++) {
                            if (j + k < length
                                    && i + k < length && j + l < length
                                    && i - l + k < length && i - l + k >= 0 && j + k + l < length
                                    && chars[i - l][j + k] == '#'
                                    && chars[i + k][j + l] == '#'
                                    && chars[i - l + k][j + k + l] == '#') {
                                result++;
                            }
                        }
                    }
                }
            }
        }

        System.out.println(result);
    }
}
