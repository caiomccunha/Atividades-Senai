package EAD;

import java.util.Scanner;

public class MatrizTransposta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matriz = new int[3][3];

        System.out.println("Insira os elemntos da matriz: ");
        for (int i = 0; i < 3; i ++){
            for (int j = 0; j < 3; j++){
                matriz[i][j] = sc.nextInt();
            }
        }
        int [][] transposta = new int[3][3];
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                transposta [i][j] = matriz[i][j];
            }
        }
        System.out.println("Matriz Transposta: ");
        System.out.println();
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                System.out.println(transposta[i][j] + "\t");
            }
            System.out.println();
        }

    }
}
