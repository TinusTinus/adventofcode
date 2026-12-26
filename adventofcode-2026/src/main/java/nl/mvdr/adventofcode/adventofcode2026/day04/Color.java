package nl.mvdr.adventofcode.adventofcode2026.day04;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

enum Color {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');
    
    private final char representation;
    
    private Color(char representation) {
        this.representation = representation;
    }
    
    static Color parse(char representation) {
        return switch (representation) {
            case '?' -> null;
            default -> Stream.of(Color.values())
            .filter(color -> color.representation == representation)
            .findFirst()
            .orElseThrow();
        };
    }
    
    static List<Color> parse(String representation) {
        var colors = representation.chars()
                .mapToObj(c -> parse((char)c))
                .toList();
        return colors;
    }
    
    char getRepresentation() {
        return representation;
    }
    
    static final String toString(List<Color> colors) {
        return colors.stream()
                .map(color -> toString(color))
                .collect(Collectors.joining());
    }
    
    private static String toString(Color color) {
        return switch (color) {
            case null -> "?";
            default -> "" + color.getRepresentation();
        };
    }
}
