package EAD;

import java.util.Scanner;

public class MatrizIdentidadeNumInserido {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o tamanho da matriz: ");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    System.out.println("Insira os valores da matriz: ");
                    matriz[i][j] = sc.nextInt();
                } else {
                    System.out.println("Insira os valores da matriz");
                    matriz[i][j] = sc.nextInt();
                }
            }
        }
        System.out.println("Matriz Identidade Tamanho " + n + " : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(matriz [i][j] + "\t");
            }
            System.out.println();
        }
    }
}