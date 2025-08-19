package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RemoverPar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List <Integer> numeros = new ArrayList<>();

        System.out.println("Insira 10 números: ");
        for (int i = 0; i < 10; i++){
            System.out.println("Número " + (i + 1) + ": ");
            int num = sc.nextInt();
            numeros.add(num);
        }
        numeros.removeIf(numero -> numero % 2 != 0 );
        System.out.println("Números pares na lista: " + numeros);
        }
    }

