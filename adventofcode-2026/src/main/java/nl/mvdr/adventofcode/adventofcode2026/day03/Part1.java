package nl.mvdr.adventofcode.adventofcode2026.day03;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.point.Point;

public class Part1 extends FoggyForest {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    int countSquares(Forest forest, Point topLeftTree) {
        var squares = 0;
        for (int offset = 1; topLeftTree.x() + offset <= forest.maxX() && topLeftTree.y() + offset <= forest.maxY(); offset++) {
            if (forest.trees().contains(new Point(topLeftTree.x() + offset, topLeftTree.y()))
                    && forest.trees().contains(new Point(topLeftTree.x(), topLeftTree.y() + offset))
                    && forest.trees().contains(new Point(topLeftTree.x() + offset, topLeftTree.y() + offset))) {
                squares++;
            }
        }
        return squares;
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day03.txt");
        LOGGER.info(result);
    }
}
 