package nl.mvdr.adventofcode.adventofcode2026.day02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class WaypointColorTest {
    
    @ParameterizedTest
    @CsvSource({
        "r, o, 1",
        "o, b, 3",
        "b, b, 6",
        "b, v, 1",
        "v, b, 5"
    })
    void testDistance(char source, char target, int expectedDistance) {
        var sourceWaypoint = WaypointColor.of(source);
        var targetWaypoint = WaypointColor.of(target);
        
        var distance = WaypointColor.distance(sourceWaypoint, targetWaypoint);
        
        assertEquals(expectedDistance, distance);
    }
}
