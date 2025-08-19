package math.abs;

import java.util.Locale;

public class atv12 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int valor = 50;

        int valor_abs =  Math.abs(valor);

        System.out.printf("O valor absoluto de %d é %d" , valor, valor_abs);
    }
}
