package nl.mvdr.adventofcode.adventofcode2026.day05;

interface Button {

    long press(long displayedInput);
    
    static Button parse(String stringRepresentation) {
        Button result;
        if (stringRepresentation.matches("\\[\\d*\\]")) {
            var a = Integer.parseInt(stringRepresentation.substring(1, stringRepresentation.length() - 1));
            result = displayedValue -> append(displayedValue, a);
        } else if (stringRepresentation.matches("\\[\\*\\d*\\]")) {
            var a = Integer.parseInt(stringRepresentation.substring(2, stringRepresentation.length() - 1));
            result = displayedValue -> multiply(displayedValue, a);
        } else if (stringRepresentation.matches("\\[/\\d*\\]")) {
            var a = Integer.parseInt(stringRepresentation.substring(2, stringRepresentation.length() - 1));
            result = displayedValue -> divide(displayedValue, a);
        } else if (stringRepresentation.matches("\\[\\d->\\d\\]")) {
            var a = Integer.parseInt(stringRepresentation.substring(1, 2));
            var b = Integer.parseInt(stringRepresentation.substring(4, 5));
            result = displayedValue -> replace(displayedValue, a, b);
        } else if (stringRepresentation.equals("[oct]")) {
            result = Button::toOctal;
        } else if (stringRepresentation.equals("[bksp]")) {
            result = Button::backspace;
        } else {
            throw new IllegalArgumentException("Unable to parse displayedValue: " + stringRepresentation);
        }
        
        return new SafeguardedButton(result);
    }

    private static long append(long displayedValue, int a) {
        return Long.parseLong("" + displayedValue + a);
    }
    
    private static long multiply(long displayedValue, int a) {
        return displayedValue * a;
    }

    private static long divide(long displayedValue, int a) {
        return displayedValue / a;
    }
    
    private static long replace(long displayedValue, int a, int b) {
        return Long.parseLong(("" + displayedValue).replaceAll("" + a, "" + b));
    }
    
    private static long toOctal(long displayedValue) {
        return Long.parseLong(Long.toOctalString(displayedValue));
    }

    private static long backspace(long displayedValue) {
        return displayedValue / 10;
    }
}
