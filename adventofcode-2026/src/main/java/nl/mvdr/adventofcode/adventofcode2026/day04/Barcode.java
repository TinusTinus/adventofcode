package nl.mvdr.adventofcode.adventofcode2026.day04;

import java.util.List;

record Barcode(List<Color> colors) {

    static Barcode parse(String representation) {
        var colors = representation.chars()
                .mapToObj(c -> Color.parse((char)c))
                .toList();
        return new Barcode(colors);
    }
    
}
