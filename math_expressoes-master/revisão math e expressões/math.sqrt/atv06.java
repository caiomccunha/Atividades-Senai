package math_sqrt;

import java.util.Locale;

public class atv06 {
        public static void main(String[] args) {
            Locale.setDefault(Locale.US);
            int valor = 225;

            double raiz = Math.sqrt(valor);

            System.out.printf("A raíz quadrada de %d é %.2f%n" , valor, raiz);
        }
    }

