package nl.mvdr.adventofcode.adventofcode2026.day03;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.point.Point;
import nl.mvdr.adventofcode.solver.IntSolver;

public class Part1 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    public int solve(Stream<String> lines) {
        Set<Point> trees = new HashSet<>();
        
        Point.parse2DMap(lines.toList(), (point, character) -> {
            if (character == '#') {
                trees.add(point);
            }
        });
        
        var maxX = Point.maxX(trees);
        var maxY = Point.maxY(trees);
        
        int squares = 0;
        for (var tree : trees) {
            for (int offset = 1; tree.x() + offset <= maxX && tree.y() + offset <= maxY; offset++) {
                if (trees.contains(new Point(tree.x() + offset, tree.y()))
                        && trees.contains(new Point(tree.x(), tree.y() + offset))
                        && trees.contains(new Point(tree.x() + offset, tree.y() + offset))) {
                    squares++;
                }
            }
        };
    
        return squares;
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day03.txt");
        LOGGER.info(result);
    }
}
 