package pl.krzysztofdebski.task9;

import com.google.ortools.Loader;
import com.google.ortools.sat.*;
import pl.krzysztofdebski.utils.ArrayUtils;
import pl.krzysztofdebski.utils.Coord;
import pl.krzysztofdebski.utils.Utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;

public class Task9b {

    private record DirectedArc(int source, int target, Literal literal) {
    }

    private static class HamiltonianCycleModel {

        static {
            Loader.loadNativeLibraries();
        }

        private final CpModel model = new CpModel();
        private final CircuitConstraint circuit = model.addCircuit();
        private final List<DirectedArc> arcs = new ArrayList<>();
        private final List<Coord> vertices = new ArrayList<>();
        private final Map<Coord, Integer> vertexToIndex = new HashMap<>();

        void addVertex(int y, int x) {
            index(y, x);
        }

        void addEdge(int y1, int x1, int y2, int x2) {
            int u = index(y1, x1);
            int v = index(y2, x2);
            addArc(u, v);
            addArc(v, u);
        }

        private void addArc(int source, int target) {
            Literal literal = model.newBoolVar("");
            circuit.addArc(source, target, literal);
            arcs.add(new DirectedArc(source, target, literal));
        }

        private int index(int y, int x) {
            return vertexToIndex.computeIfAbsent(new Coord(y, x), coord -> {
                vertices.add(coord);
                return vertices.size() - 1;
            });
        }

        Optional<List<Coord>> solve() {
            if (vertices.size() < 3) {
                return Optional.empty();
            }

            CpSolver solver = new CpSolver();
            solver.getParameters().setMaxTimeInSeconds(60.0);
            solver.getParameters().setNumSearchWorkers(8);

            CpSolverStatus status = solver.solve(model);

            if (status == CpSolverStatus.OPTIMAL || status == CpSolverStatus.FEASIBLE) {
                return Optional.of(reconstructCycle(solver));
            }

            return Optional.empty();
        }

        private List<Coord> reconstructCycle(CpSolver solver) {
            int n = vertices.size();
            int[] nextVertex = new int[n];
            for (DirectedArc arc : arcs) {
                if (solver.booleanValue(arc.literal())) {
                    nextVertex[arc.source()] = arc.target();
                }
            }

            List<Coord> cycle = new ArrayList<>(n + 1);
            int current = 0;
            for (int i = 0; i < n; i++) {
                cycle.add(vertices.get(current));
                current = nextVertex[current];
            }
            cycle.add(vertices.get(0));
            return cycle;
        }
    }

    static void main() throws IOException {
        char[][] charsRaw = Utils.readTwoDimensionsCharArray(Path.of("src/main/resources/task9/9-t.input"));
        char[][] chars = ArrayUtils.addBorder(charsRaw, '#');

        for (int i = 0; i < 100; i++) {
            for (int y = 1; y < chars.length - 1; y++) {
                for (int x = 1; x < chars[0].length - 1; x++) {
                    if (chars[y][x] == '.') {
                        boolean leftBlocked = (chars[y][x - 1] == '#' || chars[y][x - 1] == '|' || chars[y][x - 1] == '7' || chars[y][x - 1] == 'J');
                        boolean rightBlocked = (chars[y][x + 1] == '#' || chars[y][x + 1] == '|' || chars[y][x + 1] == 'F' || chars[y][x + 1] == 'L');

                        boolean upBlocked = (chars[y - 1][x] == '#' || chars[y - 1][x] == '-' || chars[y - 1][x] == 'L' || chars[y - 1][x] == 'J');
                        boolean downBlocked = (chars[y + 1][x] == '#' || chars[y + 1][x] == '-' || chars[y + 1][x] == 'F' || chars[y + 1][x] == '7');

                        boolean leftConnect = !leftBlocked && chars[y][x - 1] != '.';
                        boolean rightConnect = !rightBlocked && chars[y][x + 1] != '.';
                        boolean upConnect = !upBlocked && chars[y - 1][x] != '.';
                        boolean downConnect = !downBlocked && chars[y + 1][x] != '.';

                        if (leftConnect) {
                            if (rightConnect) {
                                chars[y][x] = '-';
                            } else if (downConnect) {
                                chars[y][x] = '7';
                            } else if (upConnect) {
                                chars[y][x] = 'J';
                            }
                        }
                        if (leftBlocked) {
                            if (upBlocked) {
                                chars[y][x] = 'F';
                            } else if (downBlocked) {
                                chars[y][x] = 'L';
                            } else if (rightBlocked) {
                                chars[y][x] = '|';
                            }
                        }

                        if (rightConnect) {
                            if (leftConnect) {
                                chars[y][x] = '-';
                            } else if (downConnect) {
                                chars[y][x] = 'F';
                            } else if (upConnect) {
                                chars[y][x] = 'L';
                            }
                        }
                        if (rightBlocked) {
                            if (upBlocked) {
                                chars[y][x] = '7';
                            } else if (downBlocked) {
                                chars[y][x] = 'J';
                            } else if (leftBlocked) {
                                chars[y][x] = '|';
                            }
                        }

                        if (upConnect) {
                            if (leftConnect) {
                                chars[y][x] = 'J';
                            } else if (downConnect) {
                                chars[y][x] = '|';
                            } else if (rightConnect) {
                                chars[y][x] = 'L';
                            }
                        }
                        if (upBlocked) {
                            if (rightBlocked) {
                                chars[y][x] = '7';
                            } else if (downBlocked) {
                                chars[y][x] = '-';
                            } else if (leftBlocked) {
                                chars[y][x] = 'F';
                            }
                        }

                        if (downConnect) {
                            if (leftConnect) {
                                chars[y][x] = '7';
                            } else if (upConnect) {
                                chars[y][x] = '|';
                            } else if (rightConnect) {
                                chars[y][x] = 'F';
                            }
                        }
                        if (downBlocked) {
                            if (rightBlocked) {
                                chars[y][x] = 'J';
                            } else if (upBlocked) {
                                chars[y][x] = '-';
                            } else if (leftBlocked) {
                                chars[y][x] = 'L';
                            }
                        }

                    }
                }
            }
        }

        HamiltonianCycleModel cycleModel = new HamiltonianCycleModel();

        for (int y = 0; y < chars.length; y++) {
            for (int x = 0; x < chars[y].length; x++) {
                if (chars[y][x] != '#') {
                    cycleModel.addVertex(y, x);
                }
            }
        }

        for (int y = 0; y < chars.length; y++) {
            for (int x = 0; x < chars[y].length; x++) {
                if (chars[y][x] == '.') {
                    boolean rightBlocked = (chars[y][x + 1] == '#' || chars[y][x + 1] == '|' || chars[y][x + 1] == 'F' || chars[y][x + 1] == 'L');
                    boolean downBlocked = (chars[y + 1][x] == '#' || chars[y + 1][x] == '-' || chars[y + 1][x] == 'F' || chars[y + 1][x] == '7');

                    if (!rightBlocked) {
                        cycleModel.addEdge(y, x, y, x + 1);
                    }
                    if (!downBlocked) {
                        cycleModel.addEdge(y, x, y + 1, x);
                    }
                } else if (chars[y][x] == '-') {
                    cycleModel.addEdge(y, x, y, x + 1);
                } else if (chars[y][x] == '|') {
                    cycleModel.addEdge(y, x, y + 1, x);
                } else if (chars[y][x] == 'L') {
                    cycleModel.addEdge(y, x, y, x + 1);
                } else if (chars[y][x] == '7') {
                    cycleModel.addEdge(y, x, y + 1, x);
                } else if (chars[y][x] == 'F') {
                    cycleModel.addEdge(y, x, y + 1, x);
                    cycleModel.addEdge(y, x, y, x + 1);
                } else if (chars[y][x] == 'J') {
                    //empty
                }
            }
        }

        List<Coord> cycle = cycleModel.solve().get();

        System.out.println(cycle);

        for (int i = 1; i < cycle.size() - 1; i++) {
            Coord prev = cycle.get(i - 1);
            Coord curr = cycle.get(i);
            Coord next = cycle.get(i + 1);

            int curry = curr.y();
            int currx = curr.x();

            int prevxdiff = prev.x() - currx;
            int prevydiff = prev.y() - curry;

            int nextxdiff = next.x() - currx;
            int nextydiff = next.y() - curry;

            if (prevxdiff == 0) {
                if (prevydiff == 1) {
                    if (nextxdiff == 0) {
                        chars[curry][currx] = '|';
                    } else if (nextxdiff == 1) {
                        chars[curry][currx] = 'F';
                    } else {
                        chars[curry][currx] = '7';
                    }
                } else if (prevydiff == -1) {
                    if (nextxdiff == 0) {
                        chars[curry][currx] = '|';
                    } else if (nextxdiff == 1) {
                        chars[curry][currx] = 'L';
                    } else {
                        chars[curry][currx] = 'J';
                    }
                }
            } else if (prevxdiff == 1) {
                if (nextydiff == 0) {
                    chars[curry][currx] = '-';
                } else if (nextydiff == 1) {
                    chars[curry][currx] = 'F';
                } else {
                    chars[curry][currx] = 'L';
                }
            } else {
                if (nextydiff == 0) {
                    chars[curry][currx] = '-';
                } else if (nextydiff == 1) {
                    chars[curry][currx] = '7';
                } else {
                    chars[curry][currx] = 'J';
                }
            }
        }

        System.out.println(cycle);

        long result = 0;

        for (int y = 0; y < chars.length; y++) {
            for (int x = 0; x < chars[y].length; x++) {
                int v = switch (chars[y][x]) {
                    case '|' -> 2;
                    case '-' -> 3;
                    case 'F' -> 5;
                    case '7' -> 7;
                    case 'L' -> 11;
                    case 'J' -> 13;
                    default -> 0;
                };
                result += v * (1 + (y - 1) + 1000L * (x - 1));
            }
        }

        System.out.println(ArrayUtils.toString(chars));
        System.out.println(result);
    }
}