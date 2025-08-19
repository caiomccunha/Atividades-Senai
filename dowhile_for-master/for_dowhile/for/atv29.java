package for_comando;

import java.util.Scanner;

public class atv29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Qual tamanho do vetor: ");
        int tamanho = sc.nextInt();

        int [] vetor = new int[tamanho];
        System.out.println("Insira os números do vetor: ");

        for (int cont = 0; cont < tamanho; cont++){
            System.out.println("Número " + (cont + 1) + " : ");
            vetor[cont] = sc.nextInt();
        }

        for (int i = 0; i < vetor.length - 1; i++){
            int indiceMin = i;
            for (int j = i + 1; j < vetor.length; j++){
                if (vetor [j] < vetor[indiceMin]){
                    indiceMin = j;
                }
            }
            int temp = vetor[indiceMin];
            vetor [indiceMin] = vetor[i];
            vetor [i] = temp;
        }
        System.out.println("Vetor Ordenado: ");
        for (int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}
