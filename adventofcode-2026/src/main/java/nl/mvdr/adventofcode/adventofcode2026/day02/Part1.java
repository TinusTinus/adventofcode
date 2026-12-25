package nl.mvdr.adventofcode.adventofcode2026.day02;

import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.solver.IntSolver;

public class Part1 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    public int solve(Stream<String> lines) {
        var line = lines.reduce((_, _) -> { throw new IllegalArgumentException("Expected single line input"); })
                .orElseThrow();
        
        var program = line.chars()
                .mapToObj(c -> WaypointColor.of((char)c))
                .toList();
        
        Robot robot = new Robot();
        for (WaypointColor nextWaypoint : program) {
            robot = robot.move(nextWaypoint);
        }
        
        return robot.distanceTraveled();
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day02.txt");
        LOGGER.info(result);
    }
}
 