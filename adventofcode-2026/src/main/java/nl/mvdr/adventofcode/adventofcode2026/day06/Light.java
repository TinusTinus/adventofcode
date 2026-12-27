package nl.mvdr.adventofcode.adventofcode2026.day06;

record Light(int id) {

    static Light parse(String stringRepresentation) {
        var id = Integer.parseInt(stringRepresentation);
        return new Light(id);
    }
}
