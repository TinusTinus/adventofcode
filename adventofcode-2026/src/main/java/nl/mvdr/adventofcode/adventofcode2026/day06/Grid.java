package nl.mvdr.adventofcode.adventofcode2026.day06;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jgrapht.Graph;
import org.jgrapht.alg.interfaces.ShortestPathAlgorithm;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DefaultUndirectedGraph;

public record Grid(Graph<Light, DefaultEdge> graph) {
    
    static Grid parse(Stream<String> lines) {
        Graph<Light, DefaultEdge> graph = new DefaultUndirectedGraph<>(DefaultEdge.class);
        
        lines.forEach(line -> {
            var parts = line.split("-");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Unable to parse input: " + line);
            }
            
            var sourceLight = Light.parse(parts[0]);
            graph.addVertex(sourceLight);
            
            Stream.of(parts[1].split(","))
                    .map(Light::parse)
                    .forEach(targetLight -> {
                        graph.addVertex(targetLight);
                        graph.addEdge(sourceLight, targetLight);
                    });
                    
        });
        
        return new Grid(graph);
    }
    
    Light findMiddleLight() {

        // The middle light is the only one with equal distance to each corner
        
        ShortestPathAlgorithm<Light, DefaultEdge> algorithm = new DijkstraShortestPath<>(graph);
        
        var shortestPathsToCorners = findCorners().stream()
                .map(algorithm::getPaths)
                .collect(Collectors.toSet());
        
        return graph.vertexSet()
                .stream()
                .filter(light -> shortestPathsToCorners.stream()
                        .map(paths -> paths.getPath(light))
                        .mapToInt(path -> path.getLength())
                        .distinct()
                        .count() == 1L)
                .reduce((_, _) -> { throw new IllegalStateException("Multiple middle lights found!"); })
                .orElseThrow();
    }
    
    private Set<Light> findCorners() {
        var corners = graph.vertexSet()
                .stream()
                .filter(light -> graph.edgesOf(light).size() == 2)
                .collect(Collectors.toSet());

        if (corners.size() != 4) {
            throw new IllegalStateException("Unexpected number of corners found: " + corners);
        }
        
        return corners;
    }
}
