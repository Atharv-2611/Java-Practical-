public class Exp05_StringAndBoxing {
    public static void main(String[] args) {
        System.out.println("=== String Class Operations ===");
        String s = "  Hello Java World  ";
        String trimmed = s.trim();

        System.out.println("Original String: '" + s + "'");
        System.out.println("Trimmed String: '" + trimmed + "'");
        System.out.println("Length: " + trimmed.length());
        System.out.println("Character at index 6: " + trimmed.charAt(6));
        System.out.println("Uppercase: " + trimmed.toUpperCase());
        System.out.println("Lowercase: " + trimmed.toLowerCase());
        System.out.println("Substring (0, 5): " + trimmed.substring(0, 5));
        System.out.println("Replace 'Java' with 'Programming': " + trimmed.replace("Java", "Programming"));
        System.out.println("Contains 'Java': " + trimmed.contains("Java"));
        System.out.println("Equals 'hello java world' (ignore case): "
                + trimmed.equalsIgnoreCase("hello java world"));
        System.out.println("Concatenated: " + trimmed.concat("!"));

        System.out.println("\n=== Boxing and Unboxing Concepts ===");
        int primitiveInt = 25;

        // Explicit Boxing (primitive -> wrapper object)
        Integer explicitBoxed = Integer.valueOf(primitiveInt);
        System.out.println("Explicit Boxing (int -> Integer): " + explicitBoxed);

        // Autoboxing (automatic primitive -> wrapper object)
        Integer autoBoxed = primitiveInt;
        System.out.println("Autoboxing (int -> Integer): " + autoBoxed);

        // Explicit Unboxing (wrapper object -> primitive)
        int explicitUnboxed = explicitBoxed.intValue();
        System.out.println("Explicit Unboxing (Integer -> int): " + explicitUnboxed);

        // Auto-unboxing (automatic wrapper object -> primitive)
        int autoUnboxed = autoBoxed;
        System.out.println("Auto-unboxing (Integer -> int): " + autoUnboxed);

        // Wrapper + String conversion example
        Double boxedDouble = 99.5; // Autoboxing double -> Double
        double unboxedDouble = boxedDouble; // Auto-unboxing Double -> double
        int parsedFromString = Integer.parseInt("150");
        System.out.println("Double Autoboxing/Unboxing value: " + unboxedDouble);
        System.out.println("Parsed Integer from String \"150\": " + parsedFromString);
    }
}
