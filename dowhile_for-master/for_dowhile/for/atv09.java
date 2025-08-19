package for_java;

import java.util.Scanner;

public class atv09 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.printf("Insira um número: ");
        int valor = sc.nextInt();
        int total = 0;

        for (int cont = 0; cont <= 10 ; cont++){
            total = valor * cont;
            System.out.printf("Tabuada do %d: " , valor);
            System.out.println(valor + " X " + cont + " = " + total);
        }
    }
}
