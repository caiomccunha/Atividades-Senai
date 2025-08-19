package math.abs;

import java.util.Locale;

public class atv14 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor =  -2.718;
        double abs =  Math.abs(valor);

        System.out.printf("O valor absoluto de " + valor + " é %.3f%n" , abs);
    }
}
