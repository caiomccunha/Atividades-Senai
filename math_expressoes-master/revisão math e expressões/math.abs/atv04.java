package math.abs;

import java.time.temporal.IsoFields;
import java.util.Locale;

public class atv04 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor = 5.5;

        double absolut = Math.abs(valor);

        System.out.printf("O valor absoluto de " + valor + " é " + absolut);
    }
}
