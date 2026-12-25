package nl.mvdr.adventofcode.adventofcode2026.day03;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

import nl.mvdr.adventofcode.solver.SolverTest;

public class Part2Test extends SolverTest<Part2> {

    public Part2Test() {
        super(Part2.class);
    }
    
    static Stream<Arguments> testSolution() {
        return Stream.of(
                Arguments.of("1", "example-day03-2-0.txt"),
                Arguments.of("1", "example-day03-2-1.txt"),
                Arguments.of("1", "example-day03-2-2.txt"),
                Arguments.of("1", "example-day03-2-3.txt"),
                Arguments.of("6", "example-day03-2-4.txt"),
                Arguments.of("6", "example-day03-2-5.txt"),
                Arguments.of("5", "example-day03-2-6.txt"),
                Arguments.of("196", "example-day03-2-7.txt"));
    }
}
