package math.pow;

import java.util.Locale;

public class atv07 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor1 = 0.5;
        int valor2 = 2;
        double potencia;
        potencia = Math.pow((double) valor1, valor2);
        System.out.printf("O valor da potência entre " + valor1 + " e %d é igual à %.2f%n", valor2, potencia);
    }
}