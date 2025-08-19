package math.pow;

import java.util.Locale;

public class atv15 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int valor1 = 2;
        double valor2 = -3;
        double potencia;
        potencia = Math.pow((double) valor1,valor2);
        System.out.printf("O valor da potência entre %d e " + valor2 + " é igual à %.2f%n", valor1, potencia);
    }
}
