package nl.mvdr.adventofcode.adventofcode2026.day05;

import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.solver.IntSolver;

public class Part1 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    public int solve(Stream<String> lines) {
        String line = lines.reduce((_, _) -> { throw new IllegalArgumentException("Expected a single line"); })
                .orElseThrow();
        
        return 3; // TODO implement
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day05.txt");
        LOGGER.info(result);
    }
}
 