package for_comando;

import java.util.Scanner;

public class atv28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Qual o tamanho do vetor: ");
        int tamanho = sc.nextInt();
        int [] vetor = new int[tamanho];
        System.out.println("Insira os números do vetor: ");

        for (int cont = 0; cont < tamanho; cont++){
            System.out.println("Número " + (cont + 1) + " : ");
            vetor [cont] = sc.nextInt();
        }
        int soma = 0;

        for (int i = 0; i < vetor.length; i++){
            soma += vetor[i];
        }
        double media = (double) soma / vetor.length;
        System.out.println("A soma dos vetores é: " + soma);
        System.out.println("A média dos números do vetor é: " + media);
        sc.close();
    }
}
