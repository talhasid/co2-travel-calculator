package co2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {
        run(
            new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8)),
            System.out,
            System.err
        );
    }

    static void run(BufferedReader reader, PrintStream out, PrintStream err) throws IOException {
        Co2Calculator calculator = new Co2Calculator();
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            if ("LIST".equalsIgnoreCase(trimmed)) {
                for (Map.Entry<String, Double> entry : calculator.getSupportedEntries().entrySet()) {
                    out.printf(Locale.ROOT, "%s: %.1f g/km%n", entry.getKey(), entry.getValue());
                }
                continue;
            }

            String[] parts = trimmed.split("\\s+");
            if (parts.length != 2) {
                err.println("Invalid input. Expected: <MODE_OR_CAR_MODEL> <DISTANCE_KM> or LIST");
                continue;
            }

            try {
                double distanceKm = Double.parseDouble(parts[1]);
                double grams = calculator.calculateGrams(parts[0], distanceKm);
                double kg = calculator.calculateKg(parts[0], distanceKm);
                out.printf(
                    Locale.ROOT,
                    "%s %.2f km -> %.2f g CO2 (%.4f kg CO2)%n",
                    parts[0].toUpperCase(Locale.ROOT),
                    distanceKm,
                    grams,
                    kg
                );
            } catch (NumberFormatException ex) {
                err.println("Invalid distance: " + parts[1]);
            } catch (IllegalArgumentException ex) {
                err.println(ex.getMessage());
            }
        }
    }
}