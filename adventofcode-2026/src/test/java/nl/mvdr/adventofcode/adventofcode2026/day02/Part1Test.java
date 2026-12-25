package nl.mvdr.adventofcode.adventofcode2026.day02;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

import nl.mvdr.adventofcode.solver.SolverTest;

public class Part1Test extends SolverTest<Part1> {

    public Part1Test() {
        super(Part1.class);
    }
    
    static Stream<Arguments> testSolution() {
        return Stream.of(
                Arguments.of("16", "example-day02-0.txt"),
                Arguments.of("11", "example-day02-1.txt"),
                Arguments.of("30", "example-day02-2.txt"),
                Arguments.of("35", "example-day02-3.txt"));
    }
}
