package nl.mvdr.adventofcode.adventofcode2026.day05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ButtonTest {
    
    @ParameterizedTest
    @CsvSource({
        "0, [3], 3",
        "3, [3], 33",
        "0, [*11], 0",
        "123, [*11], 1353",
        "118, [/7], 16",
        "16, [/7], 2",
        "101, [1->8], 808",
        "0, [0->8], 8",
        "123, [oct], 173",
        "173, [oct], 255",
        "26, [bksp], 2",
        "2, [bksp], 0",
        "0, [bksp], 0"
    })
    void test(int displayedValue, String buttonString, int expectedResult) {
        var button = Button.parse(buttonString);
        
        var result = button.press(displayedValue);
        
        assertEquals(expectedResult, result);
    }
}
