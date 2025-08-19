package math.abs;

import java.util.Locale;

public class atv20 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int valor = -500;

        int valor_abs =  Math.abs(valor);

        System.out.printf("O valor absoluto de %d é %d" , valor, valor_abs);
    }
}
