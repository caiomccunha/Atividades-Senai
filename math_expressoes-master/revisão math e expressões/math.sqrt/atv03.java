package math_sqrt;

import java.util.Locale;

public class atv03 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int valor =  2;
        double raizQuad =  Math.sqrt(valor);
        System.out.printf("A raíz quadrada de %d é %.2f%n", valor, raizQuad);
    }
}
