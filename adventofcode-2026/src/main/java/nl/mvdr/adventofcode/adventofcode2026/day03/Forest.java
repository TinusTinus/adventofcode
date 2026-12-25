package nl.mvdr.adventofcode.adventofcode2026.day03;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import nl.mvdr.adventofcode.point.Point;

record Forest(Set<Point> trees, int maxX, int maxY) {
    
    static Forest parse(List<String> lines) {
        Set<Point> trees = new HashSet<>();
        
        Point.parse2DMap(lines, (point, character) -> {
            if (character == '#') {
                trees.add(point);
            }
        });
        
        var maxX = Point.maxX(trees);
        var maxY = Point.maxY(trees);
        
        return new Forest(trees, maxX, maxY); 
    }
}
