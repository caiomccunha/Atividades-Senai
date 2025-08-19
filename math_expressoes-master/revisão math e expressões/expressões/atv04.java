package exp_aritméticas;

import java.util.Locale;

public class atv04 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int calculo = 25 % 4;

        System.out.printf("O resultado de 25 mod 4 é igual à %d" , calculo);
    }
}
