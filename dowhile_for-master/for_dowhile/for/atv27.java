package for_comando;

import java.util.Scanner;

public class atv27 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Qual o tamanho do vetor: ");
        int tamanho = sc.nextInt();

        int [] vetor = new int[tamanho];
        System.out.println("Insira os números do vetor: ");

        for (int i = 0; i < tamanho; i++){
            System.out.println("Número " + (i + 1) + " : ");
            vetor [i] = sc.nextInt();
        }

        int soma = 0;
        for (int j = 0; j < vetor.length; j++){
            soma += vetor[j];
        }
        System.out.println("A soma dos valores inteiros do vetor é: " + soma);
        sc.close();
    }
}
