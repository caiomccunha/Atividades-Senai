package operações;

import java.util.Scanner;

public class atv02_op {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Insira o primeiro valor: ");
        int num1 = sc.nextInt();
        System.out.println("Insira o segundo valor: ");
        int num2 = sc.nextInt();
        int diferenca = (num1 - num2);

        if(diferenca < 0){
            System.out.println("A diferença é negativa");
        }else{
            System.out.println("A diferença não é negativa");
        }
        sc.close();
    }
}
