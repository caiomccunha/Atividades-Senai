package exp_aritméticas;

import java.util.Locale;

public class atv14 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int a = 2;
        int b = 3;
        double valor =  Math.pow((int)a, b);
        double calculo = (valor) + 5 * 2;

        System.out.printf("O resultado de 3 ^ 2 + 5 * 2 é igual à %.2f%n" , calculo);
    }
}
