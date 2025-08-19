package exp_aritméticas;

import java.util.Locale;

public class atv17 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double calculo = (7 + 5) - (3 * 2);

        System.out.printf("O resultado de (7 + 5) - (3 * 2) é igual à %.2f%n" , calculo);
    }
}
