package com.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_SameValue() {
        // Given: Two feet objects with same value
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(1.0);

        // Then: They should be equal
        assertTrue(feet1.equals(feet2), "1.0 ft should equal 1.0 ft");
    }

    @Test
    void testEquality_DifferentValue() {
        // Given: Two feet objects with different values
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(2.0);

        // Then: They should NOT be equal
        assertFalse(feet1.equals(feet2), "1.0 ft should not equal 2.0 ft");
    }

    @Test
    void testEquality_NullComparison() {
        // Given: A feet object
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);

        // Then: It should not equal null
        assertFalse(feet.equals(null), "Feet should not equal null");
    }

    @Test
    void testEquality_SameReference() {
        // Given: A feet object
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);

        // Then: It should equal itself (reflexive property)
        assertTrue(feet.equals(feet), "Object should equal itself");
    }

    @Test
    void testEquality_DifferentClass() {
        // Given: A feet object and a String
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);
        String notFeet = "1.0";

        // Then: They should not be equal
        assertFalse(feet.equals(notFeet), "Feet should not equal String");
    }
}
