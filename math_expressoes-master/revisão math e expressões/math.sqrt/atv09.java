package math_sqrt;

import java.util.Locale;

public class atv09 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int valor = 10;

        double raiz = Math.sqrt(valor);

        System.out.printf("A raíz quadrada de %d é %.1f%n" , valor, raiz);
    }
}
