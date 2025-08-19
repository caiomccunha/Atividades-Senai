package math.abs;

import java.util.Locale;

public class atv02 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int valor = 15;

        int absolute = Math.abs(valor);

        System.out.printf("O valor absoluto de %d é %d" , valor, absolute);
    }
}
