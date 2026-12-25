package nl.mvdr.adventofcode.adventofcode2026.day02;

record Robot(WaypointColor position, int distanceTraveled) {
    Robot() {
        this(WaypointColor.RED, 0);
    }
    
    Robot move(WaypointColor targetWaypoint) {
        return new Robot(targetWaypoint, distanceTraveled + WaypointColor.distance(position, targetWaypoint));
    }
}
