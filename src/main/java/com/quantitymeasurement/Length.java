package com.quantitymeasurement;

public class Length {
    private final double value;
    private final LengthUnit unit;

    /**
     * Enum representing different length units and their conversion factors.
     * Base unit is INCHES. Conversion factors represent how many inches in one unit.
     */
    public enum LengthUnit {
        FEET(12.0),           // 1 foot = 12 inches
        INCHES(1.0),          // 1 inch = 1 inch (base unit)
        YARDS(36.0),          // 1 yard = 36 inches
        CENTIMETERS(0.393701); // 1 cm = 0.393701 inches

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // Constructor
    public Length(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    // Getters
    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    /**
     * Converts this length to the base unit (inches) with rounding to 6 decimal places.
     * Private helper method - encapsulation of conversion logic.
     *
     * @return the length value in inches, rounded to 6 decimal places
     */
    private double convertToBaseUnit() {
        double inches = this.value * this.unit.getConversionFactor();
        // Round to 6 decimal places to avoid floating-point precision issues
        return Math.round(inches * 1_000_000.0) / 1_000_000.0;
    }

    /**
     * Compares two Length objects for equality based on their base unit values.
     *
     * @param thatLength the Length object to compare with
     * @return true if the lengths are equal, false otherwise
     */
    public boolean compare(Length thatLength) {
        if (thatLength == null) {
            return false;
        }
        return Double.compare(this.convertToBaseUnit(), thatLength.convertToBaseUnit()) ==0;
    }

    /**
     * Overrides equals() method from Object class.
     * Provides custom equality logic based on converted values.
     *
     * @param o the object to compare with
     * @return true if the lengths are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                    // Same reference
        if (o == null || getClass() != o.getClass()) return false; // Null or different class
        Length that = (Length) o;
        return this.compare(that);
    }

    /**
     * UC5: NEW METHOD - Converts this length to the specified target unit.
     * Demonstrates immutability by returning a new Length object.
     *
     * @param targetUnit the unit to convert this length into
     * @return a new Length representing the same physical length in targetUnit
     */
    public Length convertTo(LengthUnit targetUnit) {
        // Step 1: Convert to base unit (inches)
        double inchesValue = this.convertToBaseUnit();

        // Step 2: Convert from inches to target unit
        double convertedValue = inchesValue / targetUnit.getConversionFactor();

        // Step 3: Round to 6 decimal places for consistency
        convertedValue = Math.round(convertedValue * 1_000_000.0) / 1_000_000.0;

        // Step 4: Return new Length object (immutability)
        return new Length(convertedValue, targetUnit);
    }

    /**
     * Overrides toString() for better readability.
     *
     * @return a human-readable string representation
     */
    @Override
    public String toString() {
        return value + " " + unit;
    }

    // Main method for standalone testing
    public static void main(String[] args) {
        System.out.println("=== UC5: Length Class Standalone Test ===\n");

        // Test equality
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        System.out.println("1 FEET == 12 INCHES? " + length1.equals(length2)); // true

        Length length3 = new Length(1.0, LengthUnit.YARDS);
        Length length4 = new Length(36.0, LengthUnit.INCHES);
        System.out.println("1 YARDS == 36 INCHES? " + length3.equals(length4)); // true

        Length length5 = new Length(100.0, LengthUnit.CENTIMETERS);
        Length length6 = new Length(39.3701, LengthUnit.INCHES);
        System.out.println("100 CM == 39.3701 INCHES? " + length5.equals(length6)); // true

        // Test conversion
        System.out.println("\n=== Conversion Tests ===");
        Length feetToInches = length1.convertTo(LengthUnit.INCHES);
        System.out.println("1 FEET = " + feetToInches.getValue() + " INCHES");

        Length yardsToInches = length3.convertTo(LengthUnit.INCHES);
        System.out.println("1 YARD = " + yardsToInches.getValue() + " INCHES");

        Length yardsToFeet = length3.convertTo(LengthUnit.FEET);
        System.out.println("1 YARD = " + yardsToFeet.getValue() + " FEET");
    }
}