package nl.mvdr.adventofcode.adventofcode2026.day03;

import java.util.stream.IntStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.point.Point;

public class Part1 extends FoggyForest {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    int countSquares(Forest forest, Point topLeftTree) {
        var maxOffset = Math.max(forest.maxX() - topLeftTree.x(), forest.maxY() - topLeftTree.y());
        
        return (int) IntStream.range(1, maxOffset + 1)
                .filter(offset -> containsSquare(forest, topLeftTree, offset))
                .count();
    }

    private boolean containsSquare(Forest forest, Point topLeftTree, int squareSize) {
        return forest.trees().contains(new Point(topLeftTree.x() + squareSize, topLeftTree.y()))
            && forest.trees().contains(new Point(topLeftTree.x(), topLeftTree.y() + squareSize))
            && forest.trees().contains(new Point(topLeftTree.x() + squareSize, topLeftTree.y() + squareSize));
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day03.txt");
        LOGGER.info(result);
    }
}
 