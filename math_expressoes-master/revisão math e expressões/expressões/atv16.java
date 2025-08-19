package exp_aritméticas;

import java.util.Locale;

public class atv16 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double calculo = (8 % 3) + (6 / 2);

        System.out.printf("O resultado de (8 mod 3) + (6 / 2) é igual à %.2f%n" , calculo);
    }
}
