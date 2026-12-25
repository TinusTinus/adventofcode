package nl.mvdr.adventofcode.adventofcode2026.day02;

import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.solver.IntSolver;

public class Part1 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    public int solve(Stream<String> lines) {
        var program = Program.parse(lines);
        var robot = program.execute();
        return robot.distanceTraveled();
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day02.txt");
        LOGGER.info(result);
    }
}
 