package math_sqrt;

import java.util.Locale;

public class atv01 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        //Definindo valor a ser calculado;
        int valor = 16;

        double RaizQuadrada =  Math.sqrt(valor);

        System.out.printf("A raiz quadrada de %d é %.2f%n", valor, RaizQuadrada);
    }
}
