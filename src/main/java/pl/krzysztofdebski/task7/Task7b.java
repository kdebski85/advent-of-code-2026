package pl.krzysztofdebski.task7;

import com.microsoft.z3.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task7b {
    private static final Pattern AT_PATTERN = Pattern.compile("^([A-Z]+) is at (-?\\d+),(-?\\d+)$");
    private static final Pattern FROM_PATTERN = Pattern.compile("^([A-Z]+) is ([+-]?\\d+),([+-]?\\d+) from ([A-Z]+)$");
    private static final Pattern BETWEEN_PATTERN = Pattern.compile("^([A-Z]+) is between ([A-Z]+) and ([A-Z]+)$");

    public static String solve(String puzzleInput) {
        try (Context ctx = new Context()) {
            Solver solver = ctx.mkSolver();
            Map<String, RealExpr[]> points = new HashMap<>();

            java.util.function.Function<String, RealExpr[]> getPoint = name ->
                    points.computeIfAbsent(name, k -> new RealExpr[]{
                            ctx.mkRealConst(k + "_x"),
                            ctx.mkRealConst(k + "_y")
                    });

            for (String line : puzzleInput.strip().split("\\R")) {
                Matcher m;

                if ((m = AT_PATTERN.matcher(line)).matches()) {
                    // Pattern 1: "A is at 10,20"
                    RealExpr[] p = getPoint.apply(m.group(1));
                    int x = Integer.parseInt(m.group(2));
                    int y = Integer.parseInt(m.group(3));

                    solver.add(
                            ctx.mkEq(p[0], ctx.mkReal(x)),
                            ctx.mkEq(p[1], ctx.mkReal(y))
                    );

                } else if ((m = FROM_PATTERN.matcher(line)).matches()) {
                    // Pattern 2: "B is +17,-161 from A"
                    RealExpr[] target = getPoint.apply(m.group(1));
                    int dx = Integer.parseInt(m.group(2));
                    int dy = Integer.parseInt(m.group(3));
                    RealExpr[] src = getPoint.apply(m.group(4));

                    solver.add(
                            ctx.mkEq(target[0], ctx.mkAdd(src[0], ctx.mkReal(dx))),
                            ctx.mkEq(target[1], ctx.mkAdd(src[1], ctx.mkReal(dy)))
                    );

                } else if ((m = BETWEEN_PATTERN.matcher(line)).matches()) {
                    // Pattern 3: "D is between E and B" -> 2*D == E + B
                    RealExpr[] mid = getPoint.apply(m.group(1));
                    RealExpr[] p1 = getPoint.apply(m.group(2));
                    RealExpr[] p2 = getPoint.apply(m.group(3));

                    solver.add(
                            ctx.mkEq(ctx.mkMul(ctx.mkReal(2), mid[0]), ctx.mkAdd(p1[0], p2[0])),
                            ctx.mkEq(ctx.mkMul(ctx.mkReal(2), mid[1]), ctx.mkAdd(p1[1], p2[1]))
                    );
                }
            }

            if (solver.check() == Status.SATISFIABLE) {
                Model model = solver.getModel();
                RealExpr[] shovel = getPoint.apply("X");

                // Evaluate the expressions and format as decimal strings
                RatNum ansX = (RatNum) model.eval(shovel[0], false);
                RatNum ansY = (RatNum) model.eval(shovel[1], false);

                return ansX.toDecimalString(5) + "," + ansY.toDecimalString(5);
            } else {
                return "No solution found";
            }
        }
    }

    public static void main(String[] args) throws Exception {
        String input = Files.readString(Path.of("src/main/resources/task7/7-t.input"));
        System.out.println(solve(input));
    }
}
