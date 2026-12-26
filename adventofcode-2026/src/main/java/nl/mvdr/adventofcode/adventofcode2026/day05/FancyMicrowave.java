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
    
    Set<Integer> findObtainableNumbers(int maxButtonPresses) {
        return findObtainableNumbersFrom(Set.of(0), maxButtonPresses);
    }
    
    Set<Integer> findObtainableNumbersFrom(Set<Integer> startingDisplayedNumbers, int maxRemainingButtonPresses) {
        Set<Integer> result;
        if (maxRemainingButtonPresses == 0) {
            result = startingDisplayedNumbers;
        } else {
            result = new HashSet<>(startingDisplayedNumbers);
            
            Set<Integer> newNumbers = startingDisplayedNumbers.stream()
                    .flatMap(displayedNumber -> buttons.stream().map(button -> button.press(displayedNumber)))
                    .distinct()
                    .filter(not(startingDisplayedNumbers::contains))
                    .collect(Collectors.toSet());
            result.addAll(findObtainableNumbersFrom(newNumbers, maxRemainingButtonPresses));
        }
        return result;
    }

}
