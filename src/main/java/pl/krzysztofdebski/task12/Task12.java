package pl.krzysztofdebski.task12;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import org.jgrapht.Graph;
import org.jgrapht.alg.interfaces.ShortestPathAlgorithm;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DefaultUndirectedWeightedGraph;
import org.jgrapht.graph.builder.GraphBuilder;
import pl.krzysztofdebski.utils.Coord;
import pl.krzysztofdebski.utils.Direction;
import pl.krzysztofdebski.utils.DistanceUtils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

import static java.nio.file.Files.readAllLines;
import static pl.krzysztofdebski.utils.Direction.*;

public class Task12 {

    record Edge(Direction end, long value) {
    }

    record Room(char[][] rec, boolean[][] mud) {
    }

    record Door(int y, int x, Direction side) {
    }

    static final int EXPANSIONS = 8;

    private final Map<String, Room> rooms;

    private final Map<String, Multimap<Direction, Edge>> roomEdges = new HashMap<>();

    Task12(Path input) throws IOException {
        rooms = parseInput(input);
    }

    static void main() throws IOException {
        IO.println(new Task12(Path.of("src/main/resources/task12/12-t.input")).solve(EXPANSIONS));
    }

    long solve(int expansions) {
        int topLevel = expansions + 1;
        findMundaneDistances();
        findIntermediateDistances(topLevel);
        return findFinalDistance(topLevel);
    }

    private long findFinalDistance(int topLevel) {
        return roomEdges.get(topLevel + "T").get(W).stream()
                .filter(edge -> edge.end.equals(E))
                .findFirst()
                .orElseThrow()
                .value;
    }

    private void findIntermediateDistances(int topLevel) {
        for (int level = 1; level <= topLevel; level++) {
            for (Map.Entry<String, Room> roomEntry : rooms.entrySet()) {
                String name = roomEntry.getKey();

                if (level == topLevel && !name.equals("T")) {
                    continue;
                }

                roomEdges.put(level + name, intermediateDistances(roomEntry.getValue().rec, level - 1));
            }
        }
    }

    private Multimap<Direction, Edge> intermediateDistances(char[][] rec, int prevLevel) {
        GraphBuilder<Door, DefaultEdge, ? extends DefaultUndirectedWeightedGraph<Door, DefaultEdge>> builder
                = DefaultUndirectedWeightedGraph.createBuilder(DefaultEdge.class);

        for (int y = 0; y < rec.length; y++) {
            for (int x = 0; x < rec[y].length; x++) {
                Multimap<Direction, Edge> prevEdges = roomEdges.get("" + prevLevel + rec[y][x]);
                for (Map.Entry<Direction, Edge> entry : prevEdges.entries()) {
                    Direction side = entry.getKey();
                    Door source = new Door(y, x, side);

                    builder.addEdge(source, new Door(y, x, entry.getValue().end), entry.getValue().value);

                    if (side.equals(E) && x + 1 < rec.length) {
                        builder.addEdge(source, new Door(y, x + 1, W), 1L);
                    }

                    if (side.equals(S) && y + 1 < rec.length) {
                        builder.addEdge(source, new Door(y + 1, x, N), 1L);
                    }
                }
            }
        }

        Graph<Door, DefaultEdge> graph = builder.build();
        DijkstraShortestPath<Door, DefaultEdge> shortestPath = new DijkstraShortestPath<>(graph);

        Multimap<Direction, Edge> edges = ArrayListMultimap.create();
        for (Direction from : CARDINAL_DIRECTIONS) {
            Door start = borderDoor(from, rec.length);
            if (!graph.containsVertex(start)) {
                continue;
            }
            ShortestPathAlgorithm.SingleSourcePaths<Door, DefaultEdge> paths = shortestPath.getPaths(start);
            for (Direction to : CARDINAL_DIRECTIONS) {
                Door end = borderDoor(to, rec.length);
                if (!to.equals(from) && graph.containsVertex(end)) {
                    double weight = paths.getWeight(end);
                    if (weight != Double.POSITIVE_INFINITY) {
                        edges.put(from, new Edge(to, (long) weight));
                    }
                }
            }
        }
        return edges;
    }

    private void findMundaneDistances() {
        rooms.forEach((name, room) -> {
            Multimap<Direction, Edge> edges = ArrayListMultimap.create();
            boolean[][] mud = room.mud;
            for (Direction from : CARDINAL_DIRECTIONS) {
                Coord entry = doorCoord(from, mud.length);
                Integer[][] distances = DistanceUtils.distances(entry.x(), entry.y(), mud);
                for (Direction to : CARDINAL_DIRECTIONS) {
                    Coord exit = doorCoord(to, mud.length);
                    Integer distance = distances[exit.y()][exit.x()];
                    if (!to.equals(from) && distance != null) {
                        edges.put(from, new Edge(to, distance));
                    }
                }
            }
            roomEdges.put("0" + name, edges);
        });
    }

    private static Coord doorCoord(Direction side, int size) {
        int mid = size / 2;
        return new Coord(mid + side.Δr() * mid, mid + side.Δc() * mid);
    }

    private static Door borderDoor(Direction side, int size) {
        Coord coord = doorCoord(side, size);
        return new Door(coord.y(), coord.x(), side);
    }

    private static Map<String, Room> parseInput(Path input) throws IOException {
        Map<String, Room> rooms = new HashMap<>();
        List<String> lines = readAllLines(input);
        String currentRoom = null;
        boolean[][] mud = null;
        int mudCount = 0;
        char[][] rec = null;
        int recCount = 0;
        for (String line : lines) {
            if (line.startsWith("Room \"")) {
                currentRoom = line.substring("Room \"".length()).replace("\":", "");
            } else {
                if (line.startsWith("#") || line.startsWith(".")) {
                    if (mud == null) {
                        mud = new boolean[line.length()][line.length()];
                        mudCount = 0;
                    }
                    boolean[] m = new boolean[line.length()];
                    mud[mudCount++] = m;
                    for (int i = 0; i < line.length(); i++) {
                        m[i] = line.charAt(i) == '#';
                    }
                } else if (!line.isEmpty()) {
                    if (rec == null) {
                        rec = new char[line.length()][line.length()];
                        recCount = 0;
                    }
                    rec[recCount++] = line.toCharArray();
                } else {
                    if (currentRoom != null && mud != null && rec != null) {
                        rooms.put(currentRoom, new Room(rec, mud));
                        currentRoom = null;
                        mud = null;
                        rec = null;
                    }
                }
            }
        }
        return rooms;
    }
}
