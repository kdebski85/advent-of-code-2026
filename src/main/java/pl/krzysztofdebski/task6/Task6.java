package pl.krzysztofdebski.task6;

import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DefaultUndirectedGraph;
import org.jgrapht.graph.builder.GraphBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

import static pl.krzysztofdebski.utils.ParsingUtils.uints;

public class Task6 {

    static void main() throws IOException {
        GraphBuilder<String, DefaultEdge, ? extends DefaultUndirectedGraph<String, DefaultEdge>> builder
                = DefaultUndirectedGraph.createBuilder(DefaultEdge.class);


        for (String s : Files.readAllLines(Path.of("src/main/resources/task6/6-t.input"))) {
            List<Integer> ints = uints(s);
            Integer first = ints.getFirst();
            for (Integer anInt : ints) {
                if (!anInt.equals(first)) {
                    builder.addEdge(first.toString(), anInt.toString());
                }
            }
        }

        DefaultUndirectedGraph<String, DefaultEdge> graph = builder.build();

        List<String> corners = new ArrayList<>();

        graph.vertexSet().forEach(vertex -> {
            int size = graph.outgoingEdgesOf(vertex).size();
            if (size == 2) {
                corners.add(vertex);
            }
        });

        Collections.sort(corners);

        DijkstraShortestPath<String, DefaultEdge> dijkstraShortestPath = new DijkstraShortestPath<>(graph);

        System.out.println(dijkstraShortestPath.getPath(corners.get(0), corners.get(2)).getLength());
        System.out.println(dijkstraShortestPath.getPath(corners.get(1), corners.get(3)).getLength());
        System.out.println(dijkstraShortestPath.getPath(corners.get(0), corners.get(3)).getLength());
        System.out.println(dijkstraShortestPath.getPath(corners.get(3), corners.get(1)).getLength());


        String s1 = dijkstraShortestPath.getPath(corners.get(0), corners.get(2)).getVertexList().get(20);
        String s2 = dijkstraShortestPath.getPath(corners.get(3), corners.get(1)).getVertexList().get(20);

        String x = dijkstraShortestPath.getPath(s1, s2).getVertexList().get(20);

        System.out.println(x);
    }

}