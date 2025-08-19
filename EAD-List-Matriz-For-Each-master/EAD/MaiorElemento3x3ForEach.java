package EAD;

import java.util.Random;
import java.util.Scanner;

public class MaiorElemento3x3ForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matriz = new int[3][3];
        Random numMatriz = new Random();

        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                matriz [i][j] = numMatriz.nextInt(100);
            }
        }
        int maiorElemento = encontraMaior (matriz);
        System.out.println("O maior elemento da matriz é: " + maiorElemento);
        for (int []linha : matriz){
            for (int elemento : linha){
                System.out.println(elemento + "\t");
            }
            System.out.println();
        }
        }
        public static int encontraMaior (int [][] matriz){
        int maiorElemento = Integer.MIN_VALUE;
            for (int [] linha : matriz){
                for (int elemento : linha){
                    if (elemento > maiorElemento){
                        maiorElemento = elemento;
                    }
        }

        }
            return  maiorElemento;
    }
}
