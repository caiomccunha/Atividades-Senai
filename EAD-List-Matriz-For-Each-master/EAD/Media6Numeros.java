package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Media6Numeros {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            List<Integer> numeros = new ArrayList<>();
            Random random = new Random();

            for (int i = 0; i < 6; i++) {
                System.out.print("Número " + (i + 1) + ": ");
                int num = sc.nextInt();
                numeros.add(num);
            }

            int soma = 0;
            for (int number : numeros) {
                soma += number;
            }
            double media = (double) soma / 6;
            sc.close();

            System.out.println("A soma dos números inseridos é: " + soma);
            System.out.println();
            System.out.println("A média dos números inseridos é: " + media);
        }
    }


