package nl.mvdr.adventofcode.adventofcode2026.day05;

interface Button {

    int press(int value);
    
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
        return result;
    }

    private static int append(int displayedValue, int a) {
        return Integer.parseInt("" + displayedValue + a);
    }
    
    private static int multiply(int dispayedValue, int a) {
        return dispayedValue * a;
    }

    private static int divide(int displayedValue, int a) {
        return displayedValue / a;
    }
    
    private static int replace(int displayedValue, int a, int b) {
        return Integer.parseInt(("" + displayedValue).replaceAll("" + a, "" + b));
    }
    
    private static int toOctal(int displayedValue) {
        return Integer.parseInt(Integer.toOctalString(displayedValue));
    }

    private static int backspace(int displayedValue) {
        return displayedValue / 10;
    }
}
