package nl.mvdr.adventofcode.adventofcode2026.day02;

import java.util.stream.Stream;

enum WaypointColor {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');
    
    private final char representation;
    
    private WaypointColor(char representation) {
        this.representation = representation;
    }
    
    static WaypointColor of(char representation) {
        return Stream.of(WaypointColor.values())
                .filter(color -> color.representation == representation)
                .findFirst()
                .orElseThrow();
    }
    
    static int distance(WaypointColor startingPosition, WaypointColor nextWaypoint) {
        int result = nextWaypoint.ordinal() - startingPosition.ordinal();
        if (result < 1) {
            result += WaypointColor.values().length;
        }
        return result;
    }
}
