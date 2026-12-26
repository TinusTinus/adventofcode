package nl.mvdr.adventofcode.adventofcode2026.day04;

import java.util.List;
import java.util.Objects;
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
        var sequence = IntStream.iterate(1, i -> i + 1)
                .mapToObj(this::findInstructionSequence)
                .filter(Objects::nonNull)
                .findFirst()
                .orElseThrow(() -> new NoSuchSequenceException());
        
        LOGGER.info("Minimum instruction sequence for {}: {}", this, Color.toString(sequence)); // TODO reduce log level to debug
        
        return sequence.size();
    }
    
    private List<Color> findInstructionSequence(int length) {
        try {
            return IntStream.range(0, length)
                    .mapToObj(i -> IntStream.range(0, colors.size() / length)
                            .mapToObj(j -> colors.get(i + j * length))
                            .filter(Objects::nonNull)
                            .distinct()
                            .reduce((_, _) -> { throw new NoSuchSequenceException(); })
                            .orElse(Color.ORANGE))
                    .toList();
        } catch (NoSuchSequenceException e) {
            LOGGER.trace("No sequence with length {} found for barcode {}", length, this, e);
            return null;
        }
    }
    
    @Override
    public final String toString() {
        return Color.toString(colors);
    }
}
