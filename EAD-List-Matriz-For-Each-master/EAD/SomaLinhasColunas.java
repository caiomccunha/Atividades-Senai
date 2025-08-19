package EAD;
import java.util.Random;
public class SomaLinhasColunas {
    public static void main(String[] args) {
                int[][] matriz = new int[4][4];
                Random random = new Random();

                // Preenchendo a matriz com números aleatórios
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        matriz[i][j] = random.nextInt(100); // números aleatórios de 0 a 99
                    }
                }

                // Calculando a soma de cada linha
                for (int i = 0; i < 4; i++) {
                    int somaLinha = 0;
                    for (int j = 0; j < 4; j++) {
                        somaLinha += matriz[i][j];
                    }
                    System.out.println("Soma da linha " + (i + 1) + ": " + somaLinha);
                }

                // Calculando a soma de cada coluna
                for (int j = 0; j < 4; j++) {
                    int somaColuna = 0;
                    for (int i = 0; i < 4; i++) {
                        somaColuna += matriz[i][j];
                    }
                    System.out.println("Soma da coluna " + (j + 1) + ": " + somaColuna);
                }

                // Exibindo a matriz
                System.out.println("Matriz:");
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        System.out.print(matriz[i][j] + "\t");
                    }
                    System.out.println();
                }
            }
        }
