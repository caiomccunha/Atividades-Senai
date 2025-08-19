package EAD;

import java.util.Random;

public class SomaMatriz4x4ForEach {
    public static void main(String[] args) {
        int[][] matriz = new int[4][4];
        Random numAleatorios = new Random();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matriz[i][j] = numAleatorios.nextInt(100);
            }
        }
        for (int i = 0; i < 4; i++) {
            int somaLinha = 0;
            for (int j = 0; j < 4; j++) {
                somaLinha += matriz[i][j];
            }
            System.out.println("Soma linha" + (i + 1) + " : " + somaLinha);
            System.out.println();
        }
        for (int j = 0; j < 4; j++) {
            int somaColuna = 0;
            for (int i = 0; i < 4; i++) {
                somaColuna += matriz[i][j];
            }
            System.out.println("Soma das Colunas: " + (j + 1) + " : " + somaColuna);
            System.out.println();
        }
        System.out.println("Matriz: ");
        for (int [] row : matriz){
            for (int element: row){
                System.out.println();
                System.out.println(element + "\t");

            }
        }
    }
}
