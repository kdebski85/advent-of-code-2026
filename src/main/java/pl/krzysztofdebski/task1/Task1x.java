package pl.krzysztofdebski.task1;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import static java.nio.file.Files.readAllLines;

public class Task1x {

    public static void main(String[] args) throws IOException {
        long result = 1;
        Map<Integer, Integer> map = new HashMap<>();
        for (String line : readAllLines(Path.of("src/main/resources/task1/1-task.input"))) {
            int i = Integer.parseInt(line);
            map.compute(i, (k, v) -> v == null ? 1 : v + 1);
        }

        for (Integer i : map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList()) {
            result *= i;
        }

        System.out.println(result);
    }
}
