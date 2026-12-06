public class TesteConversorTemperatura {

    private static int falhas = 0;

    private static void verifica(String nome, double esperado, double obtido) {
        if (Math.abs(esperado - obtido) < 0.0001) {
            System.out.println("[OK]    " + nome);
        } else {
            System.out.println("[FALHA] " + nome + " -> esperado " + esperado + ", obtido " + obtido);
            falhas++;
        }
    }

    public static void main(String[] args) {
        // Fahrenheit -> Celsius
        verifica("212 F = 100 C", 100.0, ConversorTemperatura.fahrenheitParaCelsius(212));
        verifica("32 F = 0 C", 0.0, ConversorTemperatura.fahrenheitParaCelsius(32));

        // Celsius -> Fahrenheit
        verifica("100 C = 212 F", 212.0, ConversorTemperatura.celsiusParaFahrenheit(100));
        verifica("-40 C = -40 F", -40.0, ConversorTemperatura.celsiusParaFahrenheit(-40));

        if (falhas > 0) {
            System.out.println(falhas + " teste(s) falharam.");
            System.exit(1); // faz o build do Jenkins ficar vermelho
        }
        System.out.println("Todos os testes passaram.");
    }
}
