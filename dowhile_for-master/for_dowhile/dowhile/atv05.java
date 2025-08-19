package dowhile_java;

import java.util.Scanner;

public class atv05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira um valor: ");
        int num = sc.nextInt();
        int cont = 1;
        int total ;

        do{
            total = num * cont;
            System.out.printf("A tabuada do %d%n" , num);
            System.out.println(num + " X " + cont + " = " + total);
            cont++;
        }while (cont <= 10);
    }
}
