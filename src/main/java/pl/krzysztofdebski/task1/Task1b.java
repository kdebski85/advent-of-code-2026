package pl.krzysztofdebski.task1;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

import static java.nio.file.Files.readAllLines;

public class Task1b {


    public static void main(String[] args) throws IOException {
        long result = 1;
        int[] o = new int[1000];
        for (String line : readAllLines(Path.of("src/main/resources/task1/1-task.input"))) {
            int i = Integer.parseInt(line);
            o[i]++;
        }

        int[] o2 = Arrays.stream(o).boxed()
                .filter(i -> i > 0)
                .sorted()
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


