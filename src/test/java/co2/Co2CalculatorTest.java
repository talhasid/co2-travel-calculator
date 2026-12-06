package co2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

public class Co2CalculatorTest {

    private final Co2Calculator calculator = new Co2Calculator();

    @Test
    public void supportsAtLeastTenCarModelsAndTransportModes() {
        assertTrue(calculator.getSupportedEntries().size() >= 14);
        assertEquals(9999.0, calculator.calculateGrams("VW-GOLF-1.5-TSI", 10.0), 1e-9);
        assertEquals(250.0, calculator.calculateGrams("vw-golf-1.5-ehybrid", 10.0), 1e-9);
        assertEquals(0.0, calculator.calculateGrams("VW-ID3-PRO", 50.0), 1e-9);
        assertEquals(680.0, calculator.calculateGrams("BUS", 10.0), 1e-9);
    }

    @Test
    public void calculatesKilogramsAndZeroDistance() {
        assertEquals(1.15, calculator.calculateKg("VW-GOLF-2.0-TDI", 10.0), 1e-9);
        assertEquals(0.0, calculator.calculateGrams("VW-GOLF-2.0-TSI-4MOTION", 0.0), 1e-9);
    }

    @Test
    public void rejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams(null, 10.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("   ", 10.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("UNKNOWN-CAR", 10.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("CAR", -5.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("CAR", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrams("CAR", Double.POSITIVE_INFINITY));
    }

    @Test
    public void runsStandardInputAndOutputInMain() throws IOException {
        String input = "VW-GOLF-1.5-TSI 10\nINVALID_LINE\nVW-ID3-PRO abc\n";
        ByteArrayOutputStream outBytes = new ByteArrayOutputStream();
        ByteArrayOutputStream errBytes = new ByteArrayOutputStream();

        Main.run(
            new BufferedReader(new StringReader(input)),
            new PrintStream(outBytes, true, StandardCharsets.UTF_8),
            new PrintStream(errBytes, true, StandardCharsets.UTF_8)
        );

        String outText = outBytes.toString(StandardCharsets.UTF_8);
        String errText = errBytes.toString(StandardCharsets.UTF_8);
        assertTrue(outText.contains("VW-GOLF-1.5-TSI 10.00 km -> 1220.00 g CO2 (1.2200 kg CO2)"));
        assertTrue(errText.contains("Invalid input"));
        assertTrue(errText.contains("Invalid distance"));
    }
}