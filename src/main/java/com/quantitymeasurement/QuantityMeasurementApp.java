package com.quantitymeasurement;

/**
 * UC5: Unit-to-Unit Conversion (Same Measurement Type)
 *
 * This class extends UC4 by providing explicit conversion operations between length units.
 * Features:
 * - Equality comparison (from UC3/UC4)
 * - Unit conversion (new in UC5)
 * - Method overloading for conversion methods
 *
 * @version 5.0
 * @author Development Team
 */
public class QuantityMeasurementApp {

    /**
     * Demonstrates length equality between two Length instances.
     *
     * @param length1 the first Length instance
     * @param length2 the second Length instance
     * @return true if the two lengths are equal, false otherwise
     */
    public static boolean demonstrateLengthEquality(Length length1, Length length2) {
        if (length1 == null || length2 == null) {
            return false;
        }
        return length1.equals(length2);
    }

    /**
     * Demonstrates length equality using primitive values and units.
     * Creates two Length objects and compares them.
     *
     * @param value1 the first length value
     * @param unit1 the unit of the first length
     * @param value2 the second length value
     * @param unit2 the unit of the second length
     * @return true if the two lengths are equal, false otherwise
     */
    public static boolean demonstrateLengthComparison(double value1, Length.LengthUnit unit1,
                                                      double value2, Length.LengthUnit unit2) {
        Length length1 = new Length(value1, unit1);
        Length length2 = new Length(value2, unit2);
        boolean result = length1.equals(length2);
        System.out.printf("%.4f %s == %.4f %s ? %b%n",
                value1, unit1, value2, unit2, result);
        return result;
    }

    /**
     * UC5: NEW METHOD - Demonstrates length conversion from one unit to another.
     * Method Overloading Example 1: Takes primitive values.
     *
     * @param value the length value to convert
     * @param fromUnit the source unit of the length value
     * @param toUnit the target unit to convert to
     * @return a new Length instance representing the converted length
     */
    public static Length demonstrateLengthConversion(double value,
                                                     Length.LengthUnit fromUnit,
                                                     Length.LengthUnit toUnit) {
        Length sourceLength = new Length(value, fromUnit);
        return sourceLength.convertTo(toUnit);
    }

    /**
     * UC5: NEW METHOD - Demonstrates length conversion from a Length instance to another unit.
     * Method Overloading Example 2: Takes a Length object.
     * Same method name, different parameter list - this is Method Overloading!
     *
     * @param length the Length instance to convert
     * @param toUnit the target unit to convert to
     * @return a new Length instance representing the converted length
     * @throws IllegalArgumentException if length is null
     */
    public static Length demonstrateLengthConversion(Length length, Length.LengthUnit toUnit) {
        if (length == null) {
            throw new IllegalArgumentException("Length cannot be null");
        }
        return length.convertTo(toUnit);
    }

    /**
     * Main method to demonstrate all UC5 functionality.
     */
    public static void main(String[] args) {
        System.out.println("=== UC4: Equality Checks (Preserved from UC4) ===\n");

        // UC4 Equality demonstrations
        demonstrateLengthComparison(1.0, Length.LengthUnit.FEET, 12.0, Length.LengthUnit.INCHES);
        demonstrateLengthComparison(1.0, Length.LengthUnit.YARDS, 36.0, Length.LengthUnit.INCHES);
        demonstrateLengthComparison(100.0, Length.LengthUnit.CENTIMETERS, 39.3701, Length.LengthUnit.INCHES);
        demonstrateLengthComparison(3.0, Length.LengthUnit.FEET, 1.0, Length.LengthUnit.YARDS);
        demonstrateLengthComparison(30.48, Length.LengthUnit.CENTIMETERS, 1.0, Length.LengthUnit.FEET);

        System.out.println("\n=== UC5: Unit Conversions (New in UC5) ===\n");

        // UC5 Conversion demonstrations using Method #1 (primitive parameters)
        System.out.println("--- Using Method #1 (primitive parameters) ---");

        Length feetToInches = demonstrateLengthConversion(1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES);
        System.out.printf("1.0 FEET = %.4f INCHES%n", feetToInches.getValue());

        Length yardsToInches = demonstrateLengthConversion(1.0, Length.LengthUnit.YARDS, Length.LengthUnit.INCHES);
        System.out.printf("1.0 YARDS = %.4f INCHES%n", yardsToInches.getValue());

        Length yardsToFeet = demonstrateLengthConversion(1.0, Length.LengthUnit.YARDS, Length.LengthUnit.FEET);
        System.out.printf("1.0 YARDS = %.4f FEET%n", yardsToFeet.getValue());

        Length cmToInches = demonstrateLengthConversion(1.0, Length.LengthUnit.CENTIMETERS, Length.LengthUnit.INCHES);
        System.out.printf("1.0 CENTIMETERS = %.6f INCHES%n", cmToInches.getValue());

        Length inchesToFeet = demonstrateLengthConversion(36.0, Length.LengthUnit.INCHES, Length.LengthUnit.FEET);
        System.out.printf("36.0 INCHES = %.4f FEET%n", inchesToFeet.getValue());

        Length inchesToYards = demonstrateLengthConversion(36.0, Length.LengthUnit.INCHES, Length.LengthUnit.YARDS);
        System.out.printf("36.0 INCHES = %.4f YARDS%n", inchesToYards.getValue());

        // UC5 Conversion demonstrations using Method #2 (overloaded - takes Length object)
        System.out.println("\n--- Using Method #2 (overloaded - Length object) ---");

        Length lengthInYards = new Length(2.0, Length.LengthUnit.YARDS);
        Length convertedToInches = demonstrateLengthConversion(lengthInYards, Length.LengthUnit.INCHES);
        System.out.printf("2.0 YARDS = %.4f INCHES (using overloaded method)%n", convertedToInches.getValue());

        Length lengthInFeet = new Length(5.0, Length.LengthUnit.FEET);
        Length convertedToYards = demonstrateLengthConversion(lengthInFeet, Length.LengthUnit.YARDS);
        System.out.printf("5.0 FEET = %.4f YARDS%n", convertedToYards.getValue());

        // Round-trip conversion (demonstrates reversibility)
        System.out.println("\n--- Round-Trip Conversion Test ---");
        Length original = new Length(5.0, Length.LengthUnit.YARDS);
        Length toInches = original.convertTo(Length.LengthUnit.INCHES);
        Length backToYards = toInches.convertTo(Length.LengthUnit.YARDS);
        System.out.printf("Original: 5.0 YARDS%n");
        System.out.printf("After conversion to inches: %.2f INCHES%n", toInches.getValue());
        System.out.printf("After converting back to yards: %.2f YARDS%n", backToYards.getValue());
        System.out.printf("Round-trip successful? %b%n", original.equals(backToYards));

        // Demonstrate method overloading in action
        System.out.println("\n--- Method Overloading Demonstration ---");
        System.out.println("Both methods have the SAME name 'demonstrateLengthConversion' but:");
        System.out.println("  - Method #1 takes: (double, LengthUnit, LengthUnit)");
        System.out.println("  - Method #2 takes: (Length, LengthUnit)");
        System.out.println("Java decides which method to call based on the argument types!");
    }
}