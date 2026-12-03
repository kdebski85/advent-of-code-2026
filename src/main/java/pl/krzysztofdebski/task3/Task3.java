package pl.krzysztofdebski.task3;

import java.nio.file.Path;

import static pl.krzysztofdebski.utils.Utils.readTwoDimensionsCharArray;

public class Task3 {

    static void main() {
        long result = 0;

        char[][] chars = readTwoDimensionsCharArray(Path.of("src/main/resources/task3/3-t.input"));
        int length = chars.length;

        for (int i = 0; i < length - 1; i++) {
            for (int j = 0; j < length - 1; j++) {
                if (chars[i][j] == '#') {
                    int kMax = Math.min(length - i + j, length);
                    for (int k = j + 1; k < kMax; k++) {
                        if (chars[i][k] == '#'
                                && chars[i + k - j][j] == '#'
                                && chars[i + k - j][k] == '#') {
                            result++;
                        }
                    }
                }
            }
        }

        System.out.println(result);
    }
}
