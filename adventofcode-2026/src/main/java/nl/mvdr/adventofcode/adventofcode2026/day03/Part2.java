package nl.mvdr.adventofcode.adventofcode2026.day03;

import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.solver.IntSolver;

public class Part2 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part2.class);

    @Override
    public int solve(Stream<String> lines) {
        return 3; // TODO implement
    }

    public static void main(String[] args) {
        var instance = new Part2();
        var result = instance.solve("input-day03.txt");
        LOGGER.info(result);
    }
}
 