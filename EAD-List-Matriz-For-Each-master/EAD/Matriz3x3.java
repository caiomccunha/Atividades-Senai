package EAD;

import java.util.Scanner;

public class Matriz3x3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int [][] matriz = new int [3][3];

        System.out.println("Por favor, insira 9 números para completar a matriz: ");
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                matriz[i][j] = sc.nextInt();
            }
        }
        System.out.println("Aqui está a matriz 3x3: ");
        for (int i = 0; i < 3 ; i++){
            for (int j = 0; j < 3; j++){
                System.out.println(matriz[i][j] + "\t");
            }
            System.out.println();
        }
        sc.close();
    }
}
