package pl.krzysztofdebski.task8;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static java.nio.file.Files.readAllLines;

public class Task8b_array {

    static void main() throws IOException {
        List<String> strings = readAllLines(Path.of("src/main/resources/task8/8-t.input"));
        String seed = strings.get(0).substring("Seed: ".length());
        long start = Integer.parseInt(strings.get(1).substring("Password start: ".length())) + 100_000_000_000_000L;
        long passlen = Integer.parseInt(strings.get(2).substring("Password length: ".length()));
        long[] steplengths = new long[20_000_000];

        long len = seed.length();
        steplengths[0] = len;
        int i = 1;
        while (len < passlen + start) {
            len += i;
            steplengths[i] = len;
            i++;
        }

        for (long j = start; j < start + passlen; j++) {
            long index = j - 1;
            int step = i - 1;
            while (step >= 1) {
                if (index >= steplengths[step - 1]) {
                    long n = steplengths[step] - steplengths[step - 1];
                    index = steplengths[step] - index - 2 + n;
                }

                step--;
            }
            System.out.print(seed.charAt((int) index));
        }
    }

}