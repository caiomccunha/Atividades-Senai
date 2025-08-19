package math.abs;

import java.util.Locale;

public class atv17 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor =  - 0.0001;
        double abs =  Math.abs(valor);

        System.out.printf("O valor absoluto de " + valor + " é %.4f%n" , abs);
    }
}
