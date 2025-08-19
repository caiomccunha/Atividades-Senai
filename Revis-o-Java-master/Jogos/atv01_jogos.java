package jogos;

import java.util.Scanner;

public class atv01_jogos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o primeiro número: ");
        int num1 = sc.nextInt();
        System.out.println("Insira o segundo número: ");
        int num2 = sc.nextInt();

        if (num1 > 0 && num2 > 0){
            System.out.println("Ambos os números são positivos");
        } else if (num1 > 0 && num2 < 0 || num1 < 0 && num2 > 0) {
            System.out.println("Apenas um dos valores é positivo");
        }else {
            System.out.println("Ambos os número são negativos");
        }
        sc.close();


    }
}
