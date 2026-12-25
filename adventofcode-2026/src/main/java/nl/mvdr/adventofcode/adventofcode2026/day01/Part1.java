package nl.mvdr.adventofcode.adventofcode2026.day01;

import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.MultiSet;
import org.apache.commons.collections4.multiset.HashMultiSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nl.mvdr.adventofcode.solver.IntSolver;

public class Part1 implements IntSolver {

    private static final Logger LOGGER = LoggerFactory.getLogger(Part1.class);

    @Override
    public int solve(Stream<String> lines) {
        MultiSet<Integer> ids = lines.map(Integer::valueOf)
                .collect(Collectors.toCollection(() -> new HashMultiSet<>()));
        
        return ids.uniqueSet()
                .stream()
                .sorted(Comparator.comparing(i -> ids.getCount(i)).reversed())
                .mapToInt(Integer::valueOf)
                .limit(3)
                .reduce((left, right) -> left * right)
                .orElseThrow();
    }

    public static void main(String[] args) {
        var instance = new Part1();
        var result = instance.solve("input-day01.txt");
        LOGGER.info(result);
    }
}
 