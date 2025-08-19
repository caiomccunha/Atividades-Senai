package dowhile_java;

import java.util.Scanner;

public class atv18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0;
        int num;
        do{
            System.out.println("Insira um valor: ");
            num = sc.nextInt();
            if (num % 2 == 0){
                System.out.println(num + " é par");
            }else {
                System.out.println(num + " é ímpar");
            }
            cont++;
        }while (num != 0);
    }
}
