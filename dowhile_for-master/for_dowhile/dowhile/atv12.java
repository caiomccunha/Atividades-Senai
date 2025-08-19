package dowhile_java;

import java.util.Scanner;

public class atv12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira uma palavra: ");
        String word = sc.nextLine();
        int cont = word.length() - 1;

        do{
            System.out.println(word.charAt(cont));
            cont--;
        }while (cont >= 0);
        sc.close();
    }
}
