package co2;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class Co2Calculator {

    private static final Map<String, Double> EMISSION_FACTORS_G_PER_KM = createFactors();

    private static Map<String, Double> createFactors() {
        Map<String, Double> factors = new LinkedHashMap<>();
        // Transport modes (g/km)
        factors.put("FOOT", 0.0);
        factors.put("BIKE", 0.0);
        factors.put("TRAIN", 35.0);
        factors.put("BUS", 68.0);

        // At least 10 car models with WLTP CO2 values (g/km)
        factors.put("VW-GOLF-1.5-TSI", 122.0);
        factors.put("VW-GOLF-1.5-HYBRID", 103.0);
        factors.put("VW-GOLF-2.0-TDI", 115.0);
        factors.put("VW-GOLF-1.5-EHYBRID", 25.0);
        factors.put("VW-GOLF-2.0-TSI-4MOTION", 158.0);
        factors.put("VW-GOLF-VARIANT-1.5-ETSI", 128.0);
        factors.put("VW-TROC-1.5-ETSI", 132.0);
        factors.put("VW-TROC-HYBRID", 121.0);
        factors.put("VW-PASSAT-EHYBRID", 11.0);
        factors.put("VW-ID3-PRO", 0.0);
        factors.put("VW-ID7-PRO-S", 0.0);
        return Collections.unmodifiableMap(factors);
    }

    public Map<String, Double> getSupportedEntries() {
        return EMISSION_FACTORS_G_PER_KM;
    }

    public double calculateGrams(String modeOrModel, double distanceKm) {
        if (modeOrModel == null || modeOrModel.isBlank()) {
            throw new IllegalArgumentException("Mode or car model must not be null or blank");
        }
        if (Double.isNaN(distanceKm) || Double.isInfinite(distanceKm) || distanceKm < 0.0) {
            throw new IllegalArgumentException("Distance must be a finite non-negative number");
        }

        String normalizedKey = modeOrModel.trim().toUpperCase(Locale.ROOT);
        Double factor = EMISSION_FACTORS_G_PER_KM.get(normalizedKey);
        if (factor == null) {
            throw new IllegalArgumentException("Unsupported mode or car model: " + modeOrModel);
        }

        return factor * distanceKm;
    }

    public double calculateKg(String modeOrModel, double distanceKm) {
        return calculateGrams(modeOrModel, distanceKm) / 1000.0;
    }
}