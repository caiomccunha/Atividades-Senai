package math.pow;

import java.util.Locale;

public class atv20 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor1 = 0;
        double valor2 = 0.5;
        double potencia;
        potencia = Math.pow((double) valor1,valor2);
        System.out.printf("O valor da potência entre " + valor1 + " e " + valor2 + " é igual à %.2f%n",potencia);
    }
}
