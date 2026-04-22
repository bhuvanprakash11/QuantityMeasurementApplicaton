package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementAppTest {

    @Test
    public void testFeetEquality() {
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(QuantityMeasurementApp.areLengthsEqual(feet1, feet2));
    }

    @Test
    public void testInchesEquality() {
        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(1.0, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.areLengthsEqual(inches1, inches2));
    }

    @Test
    public void testFeetInchesComparison() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.areLengthsEqual(feet, inches));
    }

    @Test
    public void testFeetInequality() {
        Length feet1 = new Length(1.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(2.0, Length.LengthUnit.FEET);
        assertFalse(QuantityMeasurementApp.areLengthsEqual(feet1, feet2));
    }

    @Test
    public void testInchesInequality() {
        Length inches1 = new Length(1.0, Length.LengthUnit.INCHES);
        Length inches2 = new Length(2.0, Length.LengthUnit.INCHES);
        assertFalse(QuantityMeasurementApp.areLengthsEqual(inches1, inches2));
    }

    @Test
    public void testCrossUnitInequality() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(13.0, Length.LengthUnit.INCHES);
        assertFalse(QuantityMeasurementApp.areLengthsEqual(feet, inches));
    }

    @Test
    public void testMultipleFeetComparison() {
        Length feet1 = new Length(2.0, Length.LengthUnit.FEET);
        Length feet2 = new Length(2.0, Length.LengthUnit.FEET);
        assertTrue(QuantityMeasurementApp.areLengthsEqual(feet1, feet2));
    }

    @Test
    public void testNullComparison() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        assertFalse(feet.equals(null));
    }

    @Test
    public void testSameReference() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(feet.equals(feet));
    }
}