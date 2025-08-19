package math.abs;

import java.util.Locale;

public class atv07 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int valor = -1234;

        int absolute =  Math.abs(valor);

        System.out.printf("O valor absoluto de %d é %d " , valor, absolute);
    }
}
