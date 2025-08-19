package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SomaNumerosAdicionados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numeros = new ArrayList<>();

        System.out.println("Digite 5 números: ");
        for (int i = 0; i < 5 ; i++){
            System.out.print("Número " + (i + 1) + ": ");
            int num = sc.nextInt();
            numeros.add(num);
        }

        int soma = 0;
        for (int number : numeros){
            soma += number;
        }
        sc.close();

        System.out.println("A soma dos números inseridos é: " + soma);
    }

}
