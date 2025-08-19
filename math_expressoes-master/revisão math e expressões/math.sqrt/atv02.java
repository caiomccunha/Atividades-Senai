package math_sqrt;

import java.util.Locale;

public class atv02 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        //Definindo valor;
        int valor = 81;
        //Criando a variável de raíz;
        double Raiz = Math.sqrt(valor);

        System.out.printf("A raíz quadrada de %d é %.2f%n", valor, Raiz);
    }
}
