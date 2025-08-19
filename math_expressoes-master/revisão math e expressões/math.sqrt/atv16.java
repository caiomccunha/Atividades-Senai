package math_sqrt;

import java.util.Locale;

public class atv16 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor = 10000;

        double raiz = Math.sqrt(valor);

        System.out.printf("A raíz quadrada de " + valor + " é %.1f%n" , raiz);
    }
}
