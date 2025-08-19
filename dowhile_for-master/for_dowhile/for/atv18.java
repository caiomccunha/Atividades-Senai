package for_comando;

import java.util.Scanner;

public class atv18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira uma palavra: ");
        String word = sc.nextLine();

        String reverseWord = "";
        for (int i = word.length() - 1; i >= 0; i--){
            reverseWord += word.charAt(i);
        }
        if (word.equalsIgnoreCase(reverseWord)){
            System.out.println("A palavra é um palíndromo");
        }else {
            System.out.println("A palavra não é um palíndromo");
        }
        sc.close();
    }
}
