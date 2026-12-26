package nl.mvdr.adventofcode.adventofcode2026.day05;

record SafeguardedButton(Button button) implements Button {
    @Override
    public long press(long displayedInput) {
        
        var result = button.press(displayedInput);
        
        if (9999 < result) {
            result = displayedInput;
        }
        
        return result;
    }
}
