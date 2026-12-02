package pl.krzysztofdebski.task2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.Files.readAllLines;

public class Task2b {

    public static void main(String[] args) throws IOException {
        long result = 0;

        char[] pattern = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};

        int[] o = new int[pattern.length];

        String line = Files.readString(Path.of("src/main/resources/task2/2-task.input"));

        for (int i : line.chars().toArray()) {
            char n = (char) i;

            for (int j = 0; j < pattern.length; j++) {
                if (n == pattern[j]) {
                    o[j]++;
                }
            }
        }

        int index = 0;
        out:while(true) {
            int old = index;
            char c = pattern[index];
            result += (long) o[index] * pattern.length;
            o[index] = 0;

            in:while(true) {
                index--;
                index += pattern.length;
                index %= pattern.length;

                if (pattern[index] == c) {
                    break out;
                }

                if (o[index] != 0) {
                    int d;
                    if (index > old) {
                        d = index - old;
                    } else {
                        d = pattern.length - old + index;
                    }

                    result += d;
                    o[index] --;
                    break in;
                }
            }
        }


        System.out.println(result);
    }
}
