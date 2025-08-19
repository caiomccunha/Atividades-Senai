package math.pow;

import java.util.Locale;

public class atv19 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor1 = (-1);
        double valor2 = 3;
        double potencia;
        potencia = Math.pow((double) valor1,valor2);
        System.out.printf("O valor da potência entre " + valor1 + " e " + valor2 + " é igual à %.1f%n",potencia);
    }
}
