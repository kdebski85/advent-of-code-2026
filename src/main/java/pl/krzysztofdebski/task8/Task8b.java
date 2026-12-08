package pl.krzysztofdebski.task8;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static java.nio.file.Files.readAllLines;

public class Task8b {

    static void main() throws IOException {
        List<String> strings = readAllLines(Path.of("src/main/resources/task8/8-t.input"));
        String seed = strings.get(0).substring("Seed: ".length());
        long start = Integer.parseInt(strings.get(1).substring("Password start: ".length())) + 100_000_000_000_000L;
        long passLen = Integer.parseInt(strings.get(2).substring("Password length: ".length()));
        int seedLen = seed.length();

        int stepCount = stepCount(seedLen, passLen + start);

        for (long passIndex = start; passIndex < start + passLen; passIndex++) {
            long index = passIndex - 1;
            long prevStepLen = length(seedLen, stepCount - 1);

            for (int step = stepCount; step >= 1; step--) {
                if (index >= prevStepLen) {
                    long stepLen = prevStepLen + step;
                    index = stepLen - index - 2 + step;
                }
                prevStepLen -= step - 1;
            }
            System.out.print(seed.charAt((int) index));
        }
    }

    private static int stepCount(long seedLen, long passLastIndex) {
        long len = seedLen;
        int stepCount = 0;
        while (len < passLastIndex) {
            stepCount++;
            len += stepCount;
        }
        return stepCount;
    }

    private static long length(int seedLen, int step) {
        return seedLen + ((long) step) * (step + 1) / 2;
    }
}