package EAD;
import java.util.Scanner;
import java.util.Random;
public class SomaColunaMatriz4x4 {
        public static void main(String[] args) {
            int[][] matrix = new int[4][4];
            Random random = new Random();

            // Preencher a matriz com números aleatórios
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    matrix[i][j] = random.nextInt(100); // Números aleatórios de 0 a 99
                }
            }

            int[] columnSums = new int[matrix[0].length];

            // Usar loop "for-each" para percorrer a matriz e calcular a soma de cada coluna
            for (int[] row : matrix) {
                for (int j = 0; j < row.length; j++) {
                    columnSums[j] += row[j];
                }
            }

            // Exibir a matriz
            System.out.println("Matriz 4x4:");
            for (int[] row : matrix) {
                for (int element : row) {
                    System.out.print(element + "\t");
                }
                System.out.println();
            }

            // Exibir as somas de cada coluna
            System.out.println("Soma de cada coluna:");
            for (int i = 0; i < columnSums.length; i++) {
                System.out.println("Coluna " + (i + 1) + ": " + columnSums[i]);
            }
        }
    }
