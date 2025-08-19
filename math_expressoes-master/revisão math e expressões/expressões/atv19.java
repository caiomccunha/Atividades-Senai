package exp_aritméticas;

import java.util.Locale;

public class atv19 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double calculo = (50 / (5 + 5) + 10);

        System.out.printf("O resultado de (50 / (5 + 5) + 10) é igual à %.2f%n" , calculo);
    }
}
