public class LegacyMetricUtils {
    public double kilometersToMiles(double km) { return km * 0.621371; }
    public double milesToKilometers(double mi) { return mi / 0.621371; }
    public double kilogramsToPounds(double kg) { return kg * 2.2046226218; }
    public double poundsToKilograms(double lb) { return lb / 2.2046226218; }
    public double celsiusToFahrenheit(double c) { return c * 9/5 + 32; }
    public double fahrenheitToCelsius(double f) { return (f - 32) * 5/9; }
}
