package nl.mvdr.adventofcode.adventofcode2026.day03;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.point.Point;

public class Part2 extends FoggyForest {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part2.class);

    @Override
    int countSquares(Forest forest, Point topLeftTree) {
        // TODO update for diagonal squares!
        var squares = 0;
        for (int offset0 = 1; offset0 <= forest.maxX() && offset0 <= forest.maxY(); offset0++) {
            for (int offset1 = 0; offset1 <= forest.maxX() && offset1 <= forest.maxY(); offset1++) {
                if (forest.trees().contains(new Point(topLeftTree.x() + offset0, topLeftTree.y() + offset1))
                        && forest.trees().contains(new Point(topLeftTree.x() - offset1, topLeftTree.y() + offset0))
                        && forest.trees().contains(new Point(topLeftTree.x() + offset0 - offset1, topLeftTree.y() + offset0 + offset1))) {
                    squares++;
                }
            }
        }
        return squares;
    }

    public static void main(String[] args) {
        var instance = new Part2();
        var result = instance.solve("input-day03.txt");
        LOGGER.info(result);
    }
}
 