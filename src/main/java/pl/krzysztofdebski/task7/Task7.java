package pl.krzysztofdebski.task7;

import pl.krzysztofdebski.utils.Coord;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task7 {

    private static final Pattern FROM = Pattern.compile("([A-Z]+) is ([0-9+-]+),([0-9+-]+) from ([A-Z]+)");
    private static final Pattern AT = Pattern.compile("([A-Z]+) is at ([0-9+-]+),([0-9+-]+)");
    private static final Pattern BETWEEN = Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");

    record REL(Coord diff, String from) {}
    record BET(String v1, String v2) {}

    static Map<String, Coord> KNOWN = new HashMap<>();
    static Map<String, REL> FROMP = new HashMap<>();
    static Map<String, BET> BETP = new HashMap<>();

    static void main() throws IOException {
        long result = 0;

        for (String line : Files.readAllLines(Path.of("src/main/resources/task7/7-t.input"))) {
            Matcher atMatcher = AT.matcher(line);
            if (atMatcher.matches()) {
                KNOWN.put(atMatcher.group(1), new Coord(Integer.parseInt(atMatcher.group(2)), Integer.parseInt(atMatcher.group(3))));
            } else {
                Matcher fromMatcher = FROM.matcher(line);
                if (fromMatcher.matches()) {
                    FROMP.put(fromMatcher.group(1), new REL(new Coord(Integer.parseInt(fromMatcher.group(2)), Integer.parseInt(fromMatcher.group(3))), fromMatcher.group(4)));
                } else  {
                    Matcher betweenMatcher = BETWEEN.matcher(line);
                    if (betweenMatcher.matches()) {
                        BETP.put(betweenMatcher.group(1), new BET(betweenMatcher.group(2), betweenMatcher.group(3)));
                    } else {
                        throw new IllegalArgumentException("Wrong format for line " + line);
                    }
                }
            }
        }

        while (!KNOWN.containsKey("SHOVEL")) {
            Iterator<Map.Entry<String, REL>> iterator = FROMP.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, REL> entry = iterator.next();
                String from = entry.getValue().from;
                String key = entry.getKey();
                Coord diff = entry.getValue().diff;
                if (KNOWN.containsKey(from)) {
                    Coord coord = KNOWN.get(from);
                    Coord coord1 = new Coord(coord.y() + diff.y(), coord.x() + diff.x());
                    KNOWN.put(key, coord1);
                    iterator.remove();
                }  else if (KNOWN.containsKey(key)) {
                    Coord coord = KNOWN.get(key);
                    System.out.println("from1");

                    Coord coord1 = new Coord(coord.y() - diff.y(), coord.x() - diff.x());
                    KNOWN.put(from, coord1);
                    iterator.remove();
                   // System.out.println("i"+i);
                }
            }
            Iterator<Map.Entry<String, BET>> iterator1 = BETP.entrySet().iterator();
            while (iterator1.hasNext()) {
                Map.Entry<String, BET> entry = iterator1.next();
                BET value = entry.getValue();
                String key = entry.getKey();
                if (KNOWN.containsKey(value.v1) && KNOWN.containsKey(value.v2)) {
                    Coord c1 = KNOWN.get(value.v1);
                    Coord c2 = KNOWN.get(value.v2);
                    KNOWN.put(key, new Coord((c1.y() + c2.y()) / 2, (c1.x() + c2.x()) /2));
                    iterator1.remove();
                } else if (KNOWN.containsKey(value.v1) && KNOWN.containsKey(key)) {
                    Coord c1 = KNOWN.get(value.v1);
                    Coord ck = KNOWN.get(key);
                    KNOWN.put(value.v2, new Coord(2 * ck.y() - c1.y(), 2 * ck.x() - c1.x()));
                    iterator1.remove();
                } else if (KNOWN.containsKey(value.v2) && KNOWN.containsKey(key)) {
                    Coord c2 = KNOWN.get(value.v2);
                    Coord ck = KNOWN.get(key);
                    KNOWN.put(value.v1, new Coord(2 * ck.y() - c2.y(), 2 * ck.x() - c2.x()));
                    iterator1.remove();
                }
            }
        }


        System.out.println(KNOWN.size());
        System.out.println(KNOWN.get("SHOVEL"));
    }

}