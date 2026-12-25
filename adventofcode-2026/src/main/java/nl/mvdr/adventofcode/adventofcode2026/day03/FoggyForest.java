package nl.mvdr.adventofcode.adventofcode2026.day03;

import java.util.stream.Stream;

import nl.mvdr.adventofcode.point.Point;
import nl.mvdr.adventofcode.solver.IntSolver;

abstract class FoggyForest implements IntSolver {

    @Override
    public int solve(Stream<String> lines) {
        var forest = Forest.parse(lines.toList());
        
        return forest.trees()
                .stream()
                .mapToInt(tree -> countSquares(forest, tree))
                .sum();
    }

    abstract int countSquares(Forest forest, Point topLeftTree);
}
 