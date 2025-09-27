public class Main {
    public static void main(String[] args) {
        UnitConverter converter = new LegacyUnitAdapter();
        System.out.println("10 km = " + converter.kmToMiles(10) + " miles");
        System.out.println("5 miles = " + converter.milesToKm(5) + " km");
        System.out.println("70 kg = " + converter.kgToPounds(70) + " lb");
        System.out.println("32 F = " + converter.fToC(32) + " C");
    }
}
