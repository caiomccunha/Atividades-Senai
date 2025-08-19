package for_comando;

import java.util.Scanner;

public class atv16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira uma palavra: ");
        String word = sc.nextLine();

        for (int cont = 0; cont < word.length(); cont++){
            System.out.println("O caractere na posição " + cont + " : " + word.charAt(cont));
        }
        sc.close();
    }
}
