package pl.krzysztofdebski.task10;

import pl.krzysztofdebski.utils.Coord;
import pl.krzysztofdebski.utils.DistanceUtils;
import pl.krzysztofdebski.utils.Utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static java.nio.file.Files.readAllLines;

public class Task10 {

    static void main() throws IOException {
        long result = 1;
        List<String> inputs = readAllLines(Path.of("src/main/resources/task10/10-t.input"));

        List<char[][]> allChars = Utils.partitionByNewLinesToCharArray(inputs);

        for (char[][] chars : allChars) {
            boolean[][] walls = new boolean[chars.length][chars[0].length];

            long sum = 0;

            List<Coord> coords = new ArrayList<>();
            List<Coord> shelters = new ArrayList<>();
            for (int y = 0; y < chars.length; y++) {
                for (int x = 0; x < chars[y].length; x++) {
                    walls[y][x] = chars[y][x] == '#';
                    if (chars[y][x] == '@') {
                        coords.add(new Coord(y, x));
                    }
                    if (chars[y][x] == 'S') {
                        shelters.add(new Coord(y, x));
                    }
                }
            }
            for (Coord coord : coords) {
                Integer[][] distances = DistanceUtils.distances(coord.x(), coord.y(), walls);

                for (Coord sh : shelters) {
                    if (distances[sh.y()][sh.x()] != null) {
                        sum += distances[sh.y()][sh.x()];
                    }
                }
            }

            result *= sum;
        }


        System.out.println(result);
    }
}