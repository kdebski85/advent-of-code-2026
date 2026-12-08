package pl.krzysztofdebski.task8;

import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static java.nio.file.Files.readAllLines;

public class Task8 {

            /*Seed: abcde
Password start: 60
Password length: 8*/

    static void main() throws IOException {
        List<String> inputs = readAllLines(Path.of("src/main/resources/task8/8-t.input"));

        String seed = inputs.get(0).substring("Seed: ".length());
        int start = Integer.parseInt(inputs.get(1).substring("Password start: ".length()));
        int passLen = Integer.parseInt(inputs.get(2).substring("Password length: ".length()));

        StringBuilder sb = new StringBuilder(seed);
        int len = seed.length();
        int i = 1;
        while (len < passLen + start) {
            String substring = sb.substring(i - 1, 2 * (i - 1) + 1);
            sb.append(StringUtils.reverse(substring));
            len = sb.length();
            i++;
        }

        System.out.println(sb.substring(start - 1, start - 1 + passLen));
    }
}