package math.abs;

import java.util.Locale;

public class atv19 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor =  -8.8;
        double abs =  Math.abs(valor);

        System.out.printf("O valor absoluto de " + valor + " é %.2f%n" , abs);
    }
}
