package math.abs;

import java.util.Locale;

public class atv13 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor =  -0.5;
        double abs =  Math.abs(valor);

        System.out.printf("O valor absoluto de " + valor + " é %.2f%n" , abs);
    }
}
