package EAD;

import java.util.Scanner;

public class SomaElementosDiagonalSecundaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        System.out.println("Insira os valores da matriz: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }
        System.out.println();
        System.out.printf("A soma dos elementos da diagonal secundária é: %d", somaDiagonalSecundaria(matriz));
    }

    public static int somaDiagonalSecundaria(int[][] matriz) {
        int soma = 0;
        int j = matriz[0].length - 1;
        for (int i = 0; i < matriz.length; i++) {
            soma += matriz[i][j];
            j--;
            if (j < 0){
                break;
            }
        }
        return soma;
    }
}

