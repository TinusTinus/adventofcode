package nl.mvdr.adventofcode.adventofcode2026.day04;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

record Barcode(List<Color> colors) {

    private static final Logger LOGGER = LoggerFactory.getLogger(Barcode.class);
    
    static Barcode parse(String representation) {
        var colors = representation.chars()
                .mapToObj(c -> Color.parse((char)c))
                .toList();
        return new Barcode(colors);
    }
    
    int findMinimumInstructionSequenceLength() {
        var result = IntStream.iterate(1, i -> i + 1)
                .filter(this::hasInstructionSequence)
                .findFirst()
                .orElseThrow();
        
        LOGGER.info("Minimum instruction sequence length for {}: {}", this, result); // TODO reduce to debug?
        
        return result;
    }
    
    private boolean hasInstructionSequence(int length) {
        return IntStream.range(0, length)
                .allMatch(i -> IntStream.range(0, colors.size() / length)
                        .mapToObj(j -> colors.get(i + j * length))
                        .filter(Objects::nonNull)
                        .distinct()
                        .count() <= 1);
    }
    
    @Override
    public final String toString() {
        return colors.stream()
                .map(this::toString)
                .collect(Collectors.joining());
    }
    
    private String toString(Color color) {
        return switch (color) {
            case null -> "?";
            default -> "" + color.getRepresentation();
        };
    }
}
