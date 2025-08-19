package exp_aritméticas;

import java.util.Locale;

public class atv21 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int a = 2;
        int b = 2;
        double valor =  Math.pow((int)a, b);
        double calculo = (10 + 5) / (valor);

        System.out.printf("O resultado de de (10 + 5) / (2^2)  é igual à %.2f%n" , calculo);
    }
}
