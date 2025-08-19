package EAD;

import java.util.Scanner;

public class MaiorElementoMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        System.out.println("Insira os valores da matriz 2");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }
        int maiorElemento = encontraMaiorElemento (matriz);
        System.out.println("O maior elemento da matriz é: " + maiorElemento);
    }
    public static int encontraMaiorElemento (int [][] matriz){
        int maiorElemnto = Integer.MAX_VALUE;

        for (int i = 0; i < matriz.length; i++){
            for (int j = 0;j < matriz[i].length; j++){
               if(matriz [i][j] > maiorElemnto){
                   maiorElemnto = matriz[i][j];
               }
            }
        }
        return maiorElemnto;
    }
}
