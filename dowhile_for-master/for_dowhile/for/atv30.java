package for_comando;

import java.util.Scanner;

public class atv30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual o tamanho do vetor: ");
        int tamanho = sc.nextInt();

        int [] vetor = new int[tamanho];
        System.out.println("Insira os núemros do vetor: ");

        for (int cont = 0; cont < tamanho; cont++){
            System.out.println("Número " + (cont + 1) + " : ");
            vetor[cont] = sc.nextInt();
        }
        int pares = 0;
        int impares = 0;
        for (int i = 0; i < vetor.length; i++){
            if (vetor [i] % 2 == 0){
                pares++;
            }else{
                impares++;
            }
        }
        System.out.println("Quantidade de pares: " + pares);
        System.out.print("Quantidade de impares: " + impares) ;
    }
}
