public class LegacyUnitAdapter implements UnitConverter {
    private final LegacyMetricUtils legacy = new LegacyMetricUtils();

    @Override public double kmToMiles(double km) { return legacy.kilometersToMiles(km); }
    @Override public double milesToKm(double miles) { return legacy.milesToKilometers(miles); }
    @Override public double kgToPounds(double kg) { return legacy.kilogramsToPounds(kg); }
    @Override public double poundsToKg(double pounds) { return legacy.poundsToKilograms(pounds); }
    @Override public double cToF(double c) { return legacy.celsiusToFahrenheit(c); }
    @Override public double fToC(double f) { return legacy.fahrenheitToCelsius(f); }
}
