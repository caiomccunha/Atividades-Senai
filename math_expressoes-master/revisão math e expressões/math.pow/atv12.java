package math.pow;

import java.util.Locale;

public class atv12 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int valor1 = 8;
        int valor2 = 2;
        double potencia;
        potencia = Math.pow((double) valor1, valor2);
        System.out.printf("O valor da potência entre %d e %d é igual à %.1f%n", valor1, valor2, potencia);
    }
}
