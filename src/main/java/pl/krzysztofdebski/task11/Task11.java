package pl.krzysztofdebski.task11;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.nio.file.Files.readAllLines;

public class Task11 {

    private static final Pattern ADD = Pattern.compile("acc = acc \\+ ([-\\d]+)");
    private static final Pattern ADD_IF = Pattern.compile("acc = acc \\+ ([-\\d]+) if acc ([><]) ([-\\d]+)");
    private static final Pattern SUB = Pattern.compile("acc = ([-\\d]+) - acc");
    private static final Pattern SUB_IF = Pattern.compile("acc = ([-\\d]+) - acc if acc ([><]) ([-\\d]+)");

    static void main() throws IOException {
        long result = 2026;
        List<String> inputs = readAllLines(Path.of("src/main/resources/task11/11-t.input"));
        for (String input : inputs) {
            Matcher addIf = ADD_IF.matcher(input);
            Matcher subIf = SUB_IF.matcher(input);
            Matcher add = ADD.matcher(input);
            Matcher sub = SUB.matcher(input);
            if (addIf.matches()) {
                String group = addIf.group(1);
                String cond = addIf.group(2);
                String val = addIf.group(3);
                if (">".equals(cond)) {
                    if (result > Long.parseLong(val)) {
                        result += Long.parseLong(group);
                    }
                } else if ("<".equals(cond)) {
                    if (result < Long.parseLong(val)) {
                        result += Long.parseLong(group);
                    }
                }
            } else if (subIf.matches()) {
                String group = subIf.group(1);
                String cond = subIf.group(2);
                String val = subIf.group(3);
                if (">".equals(cond)) {
                    if (result > Long.parseLong(val)) {
                        result = Long.parseLong(group) - result;
                    }
                } else if ("<".equals(cond)) {
                    if (result < Long.parseLong(val)) {
                        result = Long.parseLong(group) - result;
                    }
                }
            } else if (add.matches()) {
                String group = add.group(1);
                result += Long.parseLong(group);
            } else if (sub.matches()) {
                String group = sub.group(1);
                result = Long.parseLong(group) - result;
            } else{
                throw new IOException("Invalid input " + input);
            }

        }

        System.out.println(result);
    }
}