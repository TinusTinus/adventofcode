package nl.mvdr.adventofcode.adventofcode2026.day04;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

record Barcode(List<Color> colors) {

    private static final Logger LOGGER = LoggerFactory.getLogger(Barcode.class);
    
    static Barcode parse(String representation) {
        var colors = Color.parse(representation);
        return new Barcode(colors);
    }
    
    int findMinimumInstructionSequenceLength() {
        return findInstructionSequence().size();
    }

    List<Color> findInstructionSequence() {
        var sequence = IntStream.iterate(1, i -> i + 1)
                .mapToObj(this::findInstructionSequence)
                .filter(Objects::nonNull)
                .findFirst()
                .orElseThrow(() -> new NoSuchSequenceException());
        
        LOGGER.debug("Minimum instruction sequence for {}: {}", this, Color.toString(sequence));
        return sequence;
    }
    
    private List<Color> findInstructionSequence(int length) {
        try {
            return IntStream.range(0, length)
                    .mapToObj(i -> IntStream.iterate(0, j -> j + 1)
                            .map(j -> i + j * length)
                            .takeWhile(k -> k < colors.size())
                            .mapToObj(colors::get)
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
