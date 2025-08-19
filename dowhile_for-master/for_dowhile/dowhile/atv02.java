package dowhile_java;

import java.util.Scanner;

public class atv02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor;
        int soma = 0;
        do{
            System.out.print("Insira um número: ");
            valor = sc.nextInt();
            soma += valor;
        } while (valor != 0);
        System.out.printf("A soma dos números inseridos é: %d" , soma);
    }
}
