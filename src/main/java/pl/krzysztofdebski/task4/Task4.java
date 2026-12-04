package pl.krzysztofdebski.task4;

import java.io.IOException;
import java.nio.file.Path;

import static java.nio.file.Files.readAllLines;

public class Task4 {

    static void main() throws IOException {
        long total = 0;

        lines:
        for (String line : readAllLines(Path.of("src/main/resources/task4/4-t.input"))) {
            char[] chars = line.toCharArray();

            results:
            for (int result = 1; result <= chars.length; result++) {
                for (int i = 0; i < result; i++) {
                    char candidate = 'x';
                    int index = i;
                    while (index < chars.length) {
                        char c = chars[index];
                        if (c != '?') {
                            if (candidate == 'x') {
                                candidate = c;
                            }

                            if (candidate != c) {
                                continue results;
                            }
                        }
                        index += result;
                    }
                }
                total += result;
                continue lines;
            }
        }

        System.out.println(total);
    }
}