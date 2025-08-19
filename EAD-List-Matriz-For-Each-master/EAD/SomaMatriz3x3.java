package EAD;

import java.util.Scanner;

public class SomaMatriz3x3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz1 = new int[3][3];
        int[][] matriz2 = new int[3][3];

        System.out.println("Por favor, insira os números da matriz");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Insira os valores da matriz 2");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz2[i][j] = sc.nextInt();
            }
        }
        int[][] result = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result [i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }
        System.out.print("Resultado da soma das matrizes: ");
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                System.out.println(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}
