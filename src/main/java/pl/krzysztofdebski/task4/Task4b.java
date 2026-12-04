package pl.krzysztofdebski.task4;

import java.io.IOException;
import java.nio.file.Path;

import static java.nio.file.Files.readString;

public class Task4b {

    static void main() throws IOException {
        String line = readString(Path.of("src/main/resources/task4/4-t.input")).replace("\n", "");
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
            System.out.println(result);
            return;
        }
    }
}