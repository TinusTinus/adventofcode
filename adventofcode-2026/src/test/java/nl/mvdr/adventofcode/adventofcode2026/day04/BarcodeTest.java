package nl.mvdr.adventofcode.adventofcode2026.day04;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BarcodeTest {
    
    @ParameterizedTest
    @CsvSource({
        "rgbrgbrgbr, 3",
        "?rv, 2",
        "o??v???y, 5",
        "??bg?v??, 4",
        "??b?????, 1",
        "???, 1"
    })
    void testMinimumSequenceLength(String barcodeString, int expectedLength) {
        var barcode = Barcode.parse(barcodeString);
        
        var length = barcode.findMinimumInstructionSequenceLength();
        
        assertEquals(expectedLength, length);
    }
    
    @ParameterizedTest
    @CsvSource({
        "rgbrgbrgbr, rgb",
        "?rv, vr",
//        "o??v???y, ovyvo",
//        "??bg?v??, bvbg",
        "??b?????, b"
//        "???, r"
    })
    void testMinimumSequence(String barcodeString, String expectedSequenceString) {
        var barcode = Barcode.parse(barcodeString);
        
        var sequence = barcode.findInstructionSequence();
        
        var expectedSequence = Color.parse(expectedSequenceString);
        assertEquals(expectedSequence, sequence);
    }
}
