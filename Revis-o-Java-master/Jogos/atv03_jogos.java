package jogos;

import java.util.Random;
import java.util.Scanner;

public class atv03_jogos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random num = new Random();
        int num_secreto = num.nextInt(20) + 1;
        int tentativas = 3;

        System.out.println("Número Secreto Gerado!!");

        while (tentativas > 0) {
            System.out.println("Insira um valor e tente acertar o número secreto:");
            int numero = sc.nextInt();

            if (numero == num_secreto) {
                System.out.println("Parabéns, você acertou!!");
                break; // Sai do loop se o número estiver correto
            } else {
                tentativas--;
                if (tentativas > 0) {
                    System.out.println("Você errou, tente novamente!! Tentativas restantes: " + tentativas);
                } else {
                    System.out.println("Suas tentativas acabaram! O número secreto era: " + num_secreto);
                }
            }
        }

        sc.close();
    }
}
