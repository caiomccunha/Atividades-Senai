package EAD;

import java.util.Scanner;

public class PercorraMatrizForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matriz = new int[3][3];


        for (int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.println("Insira os elementos da matriz: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        for (int [] row : matriz){
            for (int elemento : row){
                System.out.println("Os números da matriz são: " + elemento + " \t");
            }
            System.out.println();
        }
    }
}
