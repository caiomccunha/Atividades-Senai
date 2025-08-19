package math_sqrt;

import java.util.Locale;

public class atv17 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor = 0.001;

        double raiz = Math.sqrt(valor);

        System.out.printf("A raíz quadrada de " + valor + " é %.3f%n" , raiz);
    }
}
