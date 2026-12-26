package nl.mvdr.adventofcode.adventofcode2026.day04;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

record Barcode(List<Color> colors) {

    static Barcode parse(String representation) {
        var colors = representation.chars()
                .mapToObj(c -> Color.parse((char)c))
                .toList();
        return new Barcode(colors);
    }
    
    int findMinimumInstructionSequenceLength() {
        return IntStream.iterate(1, i -> i + 1)
                .filter(this::hasInstructionSequence)
                .findFirst()
                .orElseThrow();
    }
    
    private boolean hasInstructionSequence(int length) {
        return IntStream.range(0, length)
                .allMatch(i -> IntStream.range(0, colors.size() / length)
                        .mapToObj(j -> colors.get(i + j * length))
                        .filter(Objects::nonNull)
                        .distinct()
                        .count() <= 1);
    }
}
