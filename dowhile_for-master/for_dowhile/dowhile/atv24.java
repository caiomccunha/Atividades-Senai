package dowhile_java;

import org.example.Main;

import java.util.Scanner;

public class atv24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        double raiz;

        do{
            System.out.println("Insira um número: ");
            num = sc.nextInt();
            raiz = Math.sqrt(num);
            System.out.printf("A raiz quadrada de %d é: %.1f%n" , num, raiz);
        }while (num > 0);
        sc.close();
    }
}
