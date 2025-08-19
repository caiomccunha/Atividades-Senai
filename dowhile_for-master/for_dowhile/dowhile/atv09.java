package dowhile_java;

import java.util.Scanner;

public class atv09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0;
        int num;
        do {
            System.out.println("Insira um número: ");
             num = sc.nextInt();
            cont++;
            System.out.println(num);

        }while (num > 0);;
    }
}
