package operações;

import java.util.Scanner;

public class atv03_op {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o primeiro valor: ");
        int num1 = sc.nextInt();
        System.out.println("Insira o segundo valor: ");
        int num2 = sc.nextInt();

        if (num1 % num2 == 0){
            System.out.println(num1 + " é divisível por " + num2);
        }else{
            System.out.println(num1 + " não é divisível por " + num2);
        }
        sc.close();
    }
}
