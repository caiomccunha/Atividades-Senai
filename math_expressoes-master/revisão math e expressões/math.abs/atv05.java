package math.abs;

import java.util.Locale;

public class atv05 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int valor =  (-100);

        int absoluto = Math.abs(valor);

        System.out.printf("O valor absoluto de %d é %d" , valor, absoluto);
    }
}
