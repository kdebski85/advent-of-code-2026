package pl.krzysztofdebski.task10;

import pl.krzysztofdebski.utils.Coord;
import pl.krzysztofdebski.utils.Direction;
import pl.krzysztofdebski.utils.DistanceUtils;
import pl.krzysztofdebski.utils.Utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

import static java.nio.file.Files.readAllLines;

public class Task10b {

    static class Wrapper {
        private final byte[] bytes;

        Wrapper(byte[] bytes) {
            this.bytes = bytes;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Wrapper wrapper = (Wrapper) o;
            return Arrays.equals(bytes, wrapper.bytes);
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(bytes);
        }
    }

    static void main() throws IOException {
        long result = 1;
        List<String> inputs = readAllLines(Path.of("src/main/resources/task10/10-t.input"));

        List<char[][]> allChars = Utils.partitionByNewLinesToCharArray(inputs);

        for (char[][] chars : allChars) {
            boolean[][] walls = new boolean[chars.length][chars[0].length];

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

            byte[] start = new byte[coords.size() * 2];
            byte[] shelter = new byte[coords.size() * 2];

            for (int j = 0; j < coords.size(); j++) {
                Coord coord = coords.get(j);
                start[2 * j] = (byte) coord.x();
                start[2 * j + 1] = (byte) coord.y();

                Integer[][] distances = DistanceUtils.distances(coord.x(), coord.y(), walls);

                for (Coord sh : shelters) {
                    if (distances[sh.y()][sh.x()] != null) {
                        shelter[2 * j] = (byte) sh.x();
                        shelter[2 * j + 1] = (byte) sh.y();
                    }
                }
            }

            Set<Wrapper> visited = new HashSet<>();
            visited.add(new Wrapper(start));

            Queue<byte[]> queue = new ArrayDeque<>();
            queue.add(start);

            int round = 1;
            int inRound = 2;
            int nextRound = 0;

            while (!queue.isEmpty()) {
                byte[] coord = queue.poll();
                inRound--;

                if (inRound == 0) {
                    round++;
                    inRound = nextRound;
                    nextRound = 0;
                }

                for (Direction direction : Direction.CARDINAL_DIRECTIONS) {
                    byte[] newCoord = new byte[coords.size() * 2];
                    for (int j = 0; j < coord.length - 1; j += 2) {
                        int x = coord[j] + direction.x();
                        int y = coord[j + 1] + direction.y();
                        if (walls[y][x]) {
                            newCoord[j] = coord[j];
                            newCoord[j + 1] = coord[j + 1];
                        } else {
                            newCoord[j] = (byte) x;
                            newCoord[j + 1] = (byte) y;
                        }
                    }

                    Wrapper wrapper = new Wrapper(newCoord);
                    if (!visited.contains(wrapper)) {
                        queue.add(newCoord);
                        visited.add(wrapper);
                        nextRound++;
                    }
                }

                if (visited.contains(new Wrapper(shelter))) {
                    System.out.println(round);
                    result *= round;
                    break;
                }
            }
        }

        System.out.println(result);
    }
}