public class ConversorTemperatura {

    // Fahrenheit -> Celsius
    public static double fahrenheitParaCelsius(double f) {
        return (f - 32) * 5.0 / 9.0;
    } 

    // Celsius -> Fahrenheit
    public static double celsiusParaFahrenheit(double c) {
        return c * 9.0 / 5.0 + 32;
    }

    public static void main(String[] args) {
        System.out.println("212 F = " + fahrenheitParaCelsius(212) + " C");
        System.out.println("100 C = " + celsiusParaFahrenheit(100) + " F");
    }
}
