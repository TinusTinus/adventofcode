package nl.mvdr.adventofcode.adventofcode2026.day02;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

record Program(List<WaypointColor> instructions) {

    static Program parse(Stream<String> lines) {
        var line = lines.reduce((_, _) -> { throw new IllegalArgumentException("Expected single line input"); })
                .orElseThrow();
        
        var instructions = line.chars()
                .mapToObj(c -> WaypointColor.of((char)c))
                .toList();
        
        return new Program(instructions);
    }
    
    Robot execute() {
        Robot robot = new Robot();
        for (WaypointColor nextWaypoint : instructions) {
            robot = robot.move(nextWaypoint);
        }
        
        return robot;
    }
    
    Program optimizeForDistance() {
        var optimizedInstructions = instructions.stream()
                .sorted(Comparator.<WaypointColor>naturalOrder().reversed())
                .toList();
        return new Program(optimizedInstructions);
    }
}
