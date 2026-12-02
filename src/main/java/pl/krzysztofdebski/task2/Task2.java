package pl.krzysztofdebski.task2;

import pl.krzysztofdebski.utils.ParsingUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;

import static java.nio.file.Files.readAllLines;

public class Task2 {

    public static void main(String[] args) throws IOException {
        long result = 0;

        char[] pattern = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};
        int index = 0;

        String line = Files.readString(Path.of("src/main/resources/task2/2-task.input"));

        for (int i : line.chars().toArray()) {
            char n = (char) i;

            do {
                result++;
                index++;
                index %= pattern.length;
            } while (pattern[index] != n);
        }

        System.out.println(result);
    }
}
