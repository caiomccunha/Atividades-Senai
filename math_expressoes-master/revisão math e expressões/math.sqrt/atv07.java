package math_sqrt;

import java.util.Locale;

public class atv07 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor = 0.25;

        double raiz = Math.sqrt(valor);

        System.out.printf("A raíz quadrada de " + valor + " é %.2f%n" , raiz);
    }
    }

