package nl.mvdr.adventofcode.adventofcode2026.day04;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.solver.IntSolver;

public class Part2 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part2.class);

    @Override
    public int solve(Stream<String> lines) {
        var barcodeString = lines.collect(Collectors.joining());
        var barcode = Barcode.parse(barcodeString);
        return barcode.findMinimumInstructionSequenceLength();
    }

    public static void main(String[] args) {
        var instance = new Part2();
        var result = instance.solve("input-day04.txt");
        LOGGER.info(result);
    }
}
 