package nl.mvdr.adventofcode.adventofcode2026.day02;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

import nl.mvdr.adventofcode.solver.SolverTest;

public class Part2Test extends SolverTest<Part2> {

    public Part2Test() {
        super(Part2.class);
    }
    
    static Stream<Arguments> testSolution() {
        return Stream.of(
                Arguments.of("32", "example-day02-4.txt"),
                Arguments.of("32", "example-day02-5.txt"),
                Arguments.of("33", "example-day02-6.txt"),
                Arguments.of("55", "example-day02-7.txt"),
                Arguments.of("103", "example-day02-8.txt"));
    }
}
