package EAD;

import java.util.Locale;
import java.util.Random;

public class MediaMatriz4x4 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int [][] matriz = new int[4][4];
        Random numerosAleatorios = new Random();
        for (int i = 0; i < 4; i++){
            for (int j = 0; j < 4; j++){
                matriz[i][j] = numerosAleatorios.nextInt(100);
            }
        }
        for (int i = 0; i < 4; i++){
            int somaLinha = 0;
            for (int j = 0; j < 4; j++){
                somaLinha += matriz[i][j];
            }
            double mediaLinha = somaLinha/4.0;
            System.out.println("Média linha " + (i + 1) + ": " + mediaLinha);
        }
        for (int j = 0; j < 4; j++){
            int somaColuna = 0;
            for (int i = 0; i < 4; i++){
                somaColuna += matriz [i][j];
            }
            double mediaColuna = somaColuna / 4.0;
            System.out.println("Média da coluna " + (j + 1) + ": " + mediaColuna);
        }
        System.out.println("Matriz: ");
        for (int i = 0; i < 4; i++){
            for (int j =0; j < 4; j++){
                System.out.println(matriz[i][j] + "\t");
            }
            System.out.println();
        }



    }
}
