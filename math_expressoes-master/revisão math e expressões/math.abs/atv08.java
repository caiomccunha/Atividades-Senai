package math.abs;

import java.util.Locale;

public class atv08 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor =  3.1415;
        double abs =  Math.abs(valor);

        System.out.printf("O valor absoluto de " + valor + " é %.4f%n" , abs);
    }
}
