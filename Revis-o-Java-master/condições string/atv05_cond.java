package condicoes;

import java.util.Scanner;

public class atv05_cond {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Insira a primeira palavra: ");
        String word1 = sc.nextLine();
        System.out.println("Insira a segunda palavra: ");
        String word2 = sc.nextLine();

        if (word1.equalsIgnoreCase(word2)){
            System.out.println("As palvras digitadas são iguais");
        }else{
            System.out.println("As palavras digitadas são diferentes");
        }
        sc.close();
    }
}
