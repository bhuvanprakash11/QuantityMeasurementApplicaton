package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    // ========== UC4: Equality Tests ==========

    @Test
    public void testFeetEquality() {
        Length l1 = new Length(1.0, Length.LengthUnit.FEET);
        Length l2 = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(l1.equals(l2));
    }

    @Test
    public void testInchesEquality() {
        Length l1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length l2 = new Length(12.0, Length.LengthUnit.INCHES);
        assertTrue(l1.equals(l2));
    }

    @Test
    public void testFeetInchesComparison() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        assertTrue(feet.equals(inches));
    }

    @Test
    public void testFeetInequality() {
        Length l1 = new Length(1.0, Length.LengthUnit.FEET);
        Length l2 = new Length(2.0, Length.LengthUnit.FEET);
        assertFalse(l1.equals(l2));
    }

    @Test
    public void testInchesInequality() {
        Length l1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length l2 = new Length(24.0, Length.LengthUnit.INCHES);
        assertFalse(l1.equals(l2));
    }

    @Test
    public void testCrossUnitInequality() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(13.0, Length.LengthUnit.INCHES);
        assertFalse(feet.equals(inches));
    }

    @Test
    public void testMultipleFeetComparison() {
        Length l1 = new Length(2.0, Length.LengthUnit.FEET);
        Length l2 = new Length(24.0, Length.LengthUnit.INCHES);
        assertTrue(l1.equals(l2));
    }

    @Test
    public void yardEquals36Inches() {
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
        assertTrue(yard.equals(inches));
    }

    @Test
    public void centimeterEquals39Point3701Inches() {
        Length cm = new Length(1.0, Length.LengthUnit.CENTIMETERS);
        Length inches = new Length(0.393701, Length.LengthUnit.INCHES);
        assertTrue(cm.equals(inches));
    }

    @Test
    public void threeFeetEqualsOneYard() {
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        assertTrue(feet.equals(yard));
    }

    @Test
    public void thirtyPoint48CmEqualsOneFoot() {
        Length cm = new Length(30.48, Length.LengthUnit.CENTIMETERS);
        Length foot = new Length(1.0, Length.LengthUnit.FEET);
        Double Expected = cm.convertTo(Length.LengthUnit.INCHES).getValue();
        System.out.println(Expected);
        Double actual= foot.convertTo(Length.LengthUnit.INCHES).getValue();
        Double exception = 0.000006 ;
        assertTrue(Expected  <= actual + exception);
    }

    @Test
    public void yardNotEqualToInches() {
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(35.0, Length.LengthUnit.INCHES);
        assertFalse(yard.equals(inches));
    }

    @Test
    public void referenceEqualitySameObject() {
        Length length = new Length(5.0, Length.LengthUnit.FEET);
        assertTrue(length.equals(length));
    }

    @Test
    public void equalsReturnsFalseForNull() {
        Length length = new Length(10.0, Length.LengthUnit.INCHES);
        assertFalse(length.equals(null));
    }

    @Test
    public void reflexiveSymmetricAndTransitiveProperty() {
        Length a = new Length(1.0, Length.LengthUnit.YARDS);
        Length b = new Length(3.0, Length.LengthUnit.FEET);
        Length c = new Length(36.0, Length.LengthUnit.INCHES);

        // Reflexive
        assertTrue(a.equals(a));
        // Symmetric
        assertTrue(a.equals(b) && b.equals(a));
        // Transitive
        assertTrue(a.equals(b) && b.equals(c) && a.equals(c));
    }

    @Test
    public void differentValuesSameUnitNotEqual() {
        Length l1 = new Length(2.0, Length.LengthUnit.YARDS);
        Length l2 = new Length(3.0, Length.LengthUnit.YARDS);
        assertFalse(l1.equals(l2));
    }

    @Test
    public void crossUnitEqualityDemonstrateMethod() {
        boolean result = QuantityMeasurementApp.demonstrateLengthEquality(
                new Length(100.0, Length.LengthUnit.CENTIMETERS),
                new Length(39.3701, Length.LengthUnit.INCHES)
        );
        assertTrue(result);
    }

    // ========== UC5: Conversion Tests (New) ==========

    @Test
    public void convertFeetToInches() {
        // Testing conversion method #1 (primitive parameters)
        Length lengthInInches = QuantityMeasurementApp.demonstrateLengthConversion(
                3.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES);
        Length expectedLength = new Length(36.0, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(lengthInInches, expectedLength));
    }

    @Test
    public void convertYardsToInchesUsingOverloadedMethod() {
        // Testing conversion method #2 (overloaded - takes Length object)
        Length lengthInYards = new Length(2.0, Length.LengthUnit.YARDS);
        Length lengthInInches = QuantityMeasurementApp.demonstrateLengthConversion(
                lengthInYards, Length.LengthUnit.INCHES);
        Length expectedLength = new Length(72.0, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.demonstrateLengthEquality(lengthInInches, expectedLength));
    }

    @Test
    public void convertInchesToFeet() {
        Length result = QuantityMeasurementApp.demonstrateLengthConversion(
                24.0, Length.LengthUnit.INCHES, Length.LengthUnit.FEET);
        assertEquals(2.0, result.getValue(), 0.0001);
    }

    @Test
    public void convertYardsToFeet() {
        Length result = QuantityMeasurementApp.demonstrateLengthConversion(
                1.0, Length.LengthUnit.YARDS, Length.LengthUnit.FEET);
        assertEquals(3.0, result.getValue(), 0.0001);
    }

    @Test
    public void convertCentimetersToInches() {
        Length result = QuantityMeasurementApp.demonstrateLengthConversion(
                2.54, Length.LengthUnit.CENTIMETERS, Length.LengthUnit.INCHES);
        assertEquals(1.0, result.getValue(), 0.0001);
    }

    @Test
    public void convertZeroValue() {
        Length result = QuantityMeasurementApp.demonstrateLengthConversion(
                0.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES);
        assertEquals(0.0, result.getValue(), 0.0001);
    }

    @Test
    public void convertNegativeValue() {
        Length result = QuantityMeasurementApp.demonstrateLengthConversion(
                -1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES);
        assertEquals(-12.0, result.getValue(), 0.0001);
    }

    @Test
    public void testRoundTripConversion() {
        Length original = new Length(5.0, Length.LengthUnit.YARDS);
        Length converted = original.convertTo(Length.LengthUnit.INCHES);
        Length backToYards = converted.convertTo(Length.LengthUnit.YARDS);
        assertTrue(original.equals(backToYards));
    }

    @Test
    public void testSameUnitConversion() {
        Length result = QuantityMeasurementApp.demonstrateLengthConversion(
                5.0, Length.LengthUnit.FEET, Length.LengthUnit.FEET);
        assertEquals(5.0, result.getValue(), 0.0001);
        assertEquals(Length.LengthUnit.FEET, result.getUnit());
    }
}