package for_comando;

import java.util.Scanner;

public class atv17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira uma palavra: ");
        String word = sc.nextLine();

        for (int cont = word.length() - 1; cont >= 0.; cont--){
            System.out.println(word.charAt(cont));
        }
        sc.close();
    }
}
