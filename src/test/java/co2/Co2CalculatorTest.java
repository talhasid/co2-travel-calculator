package co2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Co2CalculatorTest {

    private final Co2Calculator calculator = new Co2Calculator();

    @Test
    void calculatesGramsForSupportedModes() {
        assertEquals(0.0, calculator.calculateGrams("FOOT", 5.0), 1e-9);
        assertEquals(0.0, calculator.calculateGrams("BIKE", 12.0), 1e-9);
        assertEquals(350.0, calculator.calculateGrams("TRAIN", 10.0), 1e-9);
        assertEquals(850.0, calculator.calculateGrams("CAR", 5.0), 1e-9);
    }

    @Test
    void normalizesModeCaseAndWhitespace() {
        assertEquals(170.0, calculator.calculateGrams("  car ", 1.0), 1e-9);
        assertEquals(70.0, calculator.calculateGrams("train", 2.0), 1e-9);
    }

    @Test
    void handlesZeroDistance() {
        assertEquals(0.0, calculator.calculateGrams("CAR", 0.0), 1e-9);
        assertEquals(0.0, calculator.calculateKg("TRAIN", 0.0), 1e-9);
    }

    @Test
    void calculatesKilograms() {
        assertEquals(1.7, calculator.calculateKg("CAR", 10.0), 1e-9);
    }

    @Test
    void rejectsInvalidModes() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams(null, 10.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("   ", 10.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("PLANE", 10.0));
    }

    @Test
    void rejectsInvalidDistances() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("CAR", -1.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("CAR", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("CAR", Double.POSITIVE_INFINITY));
    }
}