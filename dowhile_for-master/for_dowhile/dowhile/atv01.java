package dowhile_java;

import java.util.Scanner;

public class atv01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor = 0;
        do{
            System.out.print("Insira um valor: ");
            valor = sc.nextInt();

        } while (valor > 0);
    }
}
