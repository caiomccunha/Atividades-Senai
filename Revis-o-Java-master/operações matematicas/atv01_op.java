package operações;

import java.util.Scanner;

public class atv01_op {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Insira o valor 1: ");
        int num1 = sc.nextInt();
        System.out.println("Insira o valor 2: ");
        int num2 = sc.nextInt();
        int soma = (num1 + num2);

        if (soma >= 100){
            System.out.println(soma + " é igual ou maior à 100");
        }else{
            System.out.println(soma + " é menor que 100");
        }
        sc.close();
    }
}
