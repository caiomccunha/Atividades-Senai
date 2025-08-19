package EAD;

import java.util.Scanner;

public class SomaDiagonalPrincipalMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        System.out.println("Insira os valores da matriz ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }
        int soma = 0;
        for (int i = 0; i < 3; i++){
            soma += matriz[i][i];
        }
        System.out.println("A soma dos elementos da diagonal principal é: " + soma);
    }
}
