package pl.krzysztofdebski.task1;

import pl.krzysztofdebski.utils.Utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.nio.file.Files.readAllLines;

public class Task1 {



    public static void main(String[] args) throws IOException {
        long result = 1;
        int[] o = new int[1000];
        for (String line : readAllLines(Path.of("src/main/resources/task1/1-task.input"))) {
            int i = Integer.parseInt(line);
            o[i] ++;
        }

        int[] o2 = Arrays.stream(o).boxed()
                .filter(i -> i > 0)
                .sorted(Comparator.reverseOrder())
                .mapToInt(x -> x)
                .toArray();

        for (int i = 0; i < 1000; i++) {
            int v = o[i];
            if (v == o2[0] || v == o2[1] || v == o2[2]) {
                result *= i;
            }
        }

        System.out.println(result);
    }
}
