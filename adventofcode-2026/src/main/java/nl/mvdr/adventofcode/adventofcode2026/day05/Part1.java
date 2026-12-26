package nl.mvdr.adventofcode.adventofcode2026.day05;

import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.solver.IntSolver;

public class Part1 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    public int solve(Stream<String> lines) {
        var microwave = FancyMicrowave.parse(lines);
        
        return microwave.findObtainableNumbers(3)
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day05.txt");
        LOGGER.info(result);
    }
}
 