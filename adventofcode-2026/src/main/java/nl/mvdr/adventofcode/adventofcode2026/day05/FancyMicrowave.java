package nl.mvdr.adventofcode.adventofcode2026.day05;

import static java.util.function.Predicate.not;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

record FancyMicrowave(Set<Button> buttons) {
    
    static FancyMicrowave parse(Stream<String> lines) {
        var line = lines.reduce((_, _) -> { throw new IllegalArgumentException("Expected single-line input"); })
                .orElseThrow();
        return parse(line);
    }
    
    private static FancyMicrowave parse(String stringRepresentation) {
        var buttons = Stream.of(stringRepresentation.split(" "))
                .map(Button::parse)
                .collect(Collectors.toSet());
        return new FancyMicrowave(buttons);
    }
    
    Set<Long> findObtainableNumbers(int maxButtonPresses) {
        Set<Long> result = new HashSet<>();
        var newNumbers = Set.of(0L);
        int remainingButtonPresses = maxButtonPresses;
        
        while (remainingButtonPresses != 0 && !newNumbers.isEmpty()) {
            result.addAll(newNumbers);
            newNumbers = newNumbers.stream()
                    .flatMap(displayedNumber -> buttons.stream().map(button -> button.press(displayedNumber)))
                    .distinct()
                    .filter(not(result::contains))
                    .collect(Collectors.toSet());
            remainingButtonPresses--;
        }
        result.addAll(newNumbers);
        
        return result;
    }
    
    Set<Long> findAllObtainableNumbers() {
        return findObtainableNumbers(Integer.MAX_VALUE);
    }
}
