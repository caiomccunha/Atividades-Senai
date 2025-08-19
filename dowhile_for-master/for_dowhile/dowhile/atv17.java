package dowhile_java;

import java.util.Scanner;

public class atv17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira um número: ");
        int num = sc.nextInt();
        int div = 2;
        boolean primo = true;

        do{
            if (num % div == 0){
                 primo = false;
                 break;
            }
            div++;
        }while (div <= Math.sqrt(num));

        if (primo && num > 1){
            System.out.println(num + " é primo");
        }else{
            System.out.println(num + " não é primo");
        }
        sc.close();
    }
}