package exp_aritméticas;

import java.util.Locale;

public class atv20 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double calculo = (16 % 5) * (7 - 3);

        System.out.printf("O resultado de (16 mod 5) * (7 - 3) é igual à %.2f%n" , calculo);
    }
}
