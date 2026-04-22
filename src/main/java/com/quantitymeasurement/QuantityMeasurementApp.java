package com.quantitymeasurement;

public class QuantityMeasurementApp {

    // Generic method to demonstrate Length equality check
    public static boolean areLengthsEqual(Length length1, Length length2) {
        return length1.equals(length2);
    }

    // Static method to demonstrate Feet equality check
    public static void demonstrateFeetEquality() {
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet3 = new Length(2.0, Length.LengthUnit.FEET);

        System.out.println("Feet Equality:");
        System.out.println("1.0 ft == 1.0 ft: " + areLengthsEqual(feet1, feet2));
        System.out.println("1.0 ft == 2.0 ft: " + areLengthsEqual(feet1, feet3));
    }

    // Static method to demonstrate Inches equality check
    public static void demonstrateInchesEquality() {
        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches3 = new Length(2.0, Length.LengthUnit.INCHES);

        System.out.println("\nInches Equality:");
        System.out.println("1.0 inch == 1.0 inch: " + areLengthsEqual(inches1, inches2));
        System.out.println("1.0 inch == 2.0 inch: " + areLengthsEqual(inches1, inches3));
    }

    // Static method to demonstrate Feet and Inches comparison
    public static void demonstrateFeetInchesComparison() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        Length inchesWrong = new Length(13.0, Length.LengthUnit.INCHES);

        System.out.println("\nCross-Unit Comparison:");
        System.out.println("1.0 ft == 12.0 inches: " + areLengthsEqual(feet, inches));
        System.out.println("1.0 ft == 13.0 inches: " + areLengthsEqual(feet, inchesWrong));
    }

    // Main method to demonstrate Feet and Inches equality checks
    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
        demonstrateFeetInchesComparison();
    }
}