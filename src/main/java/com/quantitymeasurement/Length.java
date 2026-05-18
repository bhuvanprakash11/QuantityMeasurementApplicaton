package com.quantitymeasurement;

public class Length {
    private final double value;
    private final LengthUnit unit;

    // Enum with conversion factors to inches (base unit)
    public enum LengthUnit {
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),           // 1 yard = 36 inches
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

    // Convert to base unit (inches) with rounding to 6 decimal places
    private double convertToBaseUnit() {
        double inches = this.value * this.unit.getConversionFactor();
        // Round to avoid floating-point precision issues
        return Math.round(inches * 1_000_000.0) / 1_000_000.0;
    }

    // Compare two Length objects
    public boolean compare(Length thatLength) {
        if (thatLength == null) {
            return false;
        }
        return Double.compare(this.convertToBaseUnit(), thatLength.convertToBaseUnit()) == 0;
    }

    // Override equals method
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                    // Same reference
        if (o == null || getClass() != o.getClass()) return false; // Null or different class
        Length that = (Length) o;
        return this.compare(that);
    }

    // Main method for standalone testing
    public static void main(String[] args) {
        Length length1 = new Length(1.0, LengthUnit.FEET);
        Length length2 = new Length(12.0, LengthUnit.INCHES);
        System.out.println("Are lengths equal? " + length1.equals(length2)); // true

        Length length3 = new Length(1.0, LengthUnit.YARDS);
        Length length4 = new Length(36.0, LengthUnit.INCHES);
        System.out.println("Are lengths equal? " + length3.equals(length4)); // true

        Length length5 = new Length(100.0, LengthUnit.CENTIMETERS);
        Length length6 = new Length(39.3701, LengthUnit.INCHES);
        System.out.println("Are lengths equal? " + length5.equals(length6)); // true
    }
}