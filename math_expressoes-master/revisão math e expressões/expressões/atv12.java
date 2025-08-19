package exp_aritméticas;

import java.util.Locale;

public class atv12 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int calculo = 45 % (7 + 3);

        System.out.printf("O resultado de 45 mod (7 + 3) é igual à %d" , calculo);
    }
}
