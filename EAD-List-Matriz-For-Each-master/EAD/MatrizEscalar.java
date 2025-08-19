package EAD;

import java.util.Scanner;

public class MatrizEscalar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double [][] matriz = new double[3][3];
        System.out.println("Digite os elementos da matriz: ");
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                matriz[i][j] = sc.nextDouble();
            }
        }
        System.out.println("Insira um número escalar: ");
        double escalar = sc.nextDouble();

        double [][] novaMatriz = new double[3][3];
            for (int i = 0; i < 3; i++){
                for (int j = 0; j < 3; j++){
                    novaMatriz [i][j] = matriz[i][j] * escalar;
                }
        }
        System.out.println("Nova matriz: ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(novaMatriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
