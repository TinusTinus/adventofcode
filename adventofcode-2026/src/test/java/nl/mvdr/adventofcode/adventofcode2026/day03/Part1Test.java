package nl.mvdr.adventofcode.adventofcode2026.day03;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

import nl.mvdr.adventofcode.solver.SolverTest;

public class Part1Test extends SolverTest<Part1> {

    public Part1Test() {
        super(Part1.class);
    }
    
    static Stream<Arguments> testSolution() {
        return Stream.of(
                Arguments.of("1", "example-day03-1-0.txt"),
                Arguments.of("1", "example-day03-1-1.txt"),
                Arguments.of("1", "example-day03-1-2.txt"),
                Arguments.of("1", "example-day03-1-3.txt"),
                Arguments.of("2", "example-day03-1-4.txt"),
                Arguments.of("2", "example-day03-1-5.txt"),
                Arguments.of("2", "example-day03-1-6.txt"),
                Arguments.of("2", "example-day03-1-7.txt"),
                Arguments.of("5", "example-day03-1-8.txt"),
                Arguments.of("30", "example-day03-1-9.txt"));
    }
}
