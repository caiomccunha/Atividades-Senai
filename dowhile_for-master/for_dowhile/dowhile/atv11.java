package dowhile_java;

import java.util.Scanner;

public class atv11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira uma palavra: ");
        String word = sc.nextLine();
        int cont = 0;

        do{
            System.out.println("O caractere na posição " + cont + " : " + word.charAt(cont));
            cont++;
        }while (cont < word.length());
        sc.close();
    }
}
