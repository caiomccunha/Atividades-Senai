package exp_aritméticas;

import java.util.Locale;

public class atv15 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int a = 3;
        int b = 2;
        double valor =  Math.pow((int)a, b);
        double calculo = (15 - 5) * (valor);

        System.out.printf("O resultado de (15 - 5) * (3 ^ 2)  é igual à %.2f%n" , calculo);
    }
}
