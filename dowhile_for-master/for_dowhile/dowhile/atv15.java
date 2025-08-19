package dowhile_java;

import java.util.Scanner;

public class atv15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira um valor: ");
        int num = sc.nextInt();
        int a = 0, b = 1;
        int i = 0;

        do{
            System.out.println(a + " ");
            int temp = a;
            a = b;
            b = temp + b;
            System.out.println("Os primeiros " + num + " números da sequência fibonacci são " + b);
            i++;
        }while (i <= num);
    }
}
