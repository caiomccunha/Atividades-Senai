package math.abs;

import java.util.Locale;

public class atv06 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        double valor = -0.01;

        double absolute = Math.abs(valor);

        System.out.printf("O valor de " + valor + " é " + absolute);

    }
}
