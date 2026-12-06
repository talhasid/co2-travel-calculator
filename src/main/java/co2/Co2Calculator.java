package co2;

import java.util.Locale;
import java.util.Map;

public class Co2Calculator {

    private static final Map<String, Double> GRAMS_PER_KM = Map.of(
        "FOOT", 0.0,
        "BIKE", 0.0,
        "TRAIN", 35.0,
        "CAR", 170.0
    );

    public double calculateGrams(String mode, double distanceKm) {
        if (mode == null || mode.isBlank()) {
            throw new IllegalArgumentException("Travel mode must not be null or blank");
        }
        if (Double.isNaN(distanceKm) || Double.isInfinite(distanceKm) || distanceKm < 0.0) {
            throw new IllegalArgumentException("Distance must be a finite non-negative number");
        }

        String normalizedMode = mode.trim().toUpperCase(Locale.ROOT);
        Double factor = GRAMS_PER_KM.get(normalizedMode);
        if (factor == null) {
            throw new IllegalArgumentException("Unsupported travel mode: " + mode);
        }

        return factor * distanceKm;
    }

    public double calculateKg(String mode, double distanceKm) {
        return calculateGrams(mode, distanceKm) / 1000.0;
    }
}