package condicoes;

import java.util.Scanner;

public class atv01_cond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma palavra: ");
        String word = sc.nextLine();

        if (word.equalsIgnoreCase("sim") || word.equalsIgnoreCase("Sim") ){
            System.out.println("A palavra digitada é 'sim'.");
        } else if (word.equalsIgnoreCase("não") || word.equalsIgnoreCase("Não") || word.equalsIgnoreCase("nao") || word.equalsIgnoreCase("Nao")) {
            System.out.println("A palavra digitada é 'não'");
        }else{
            System.out.println("A palavra digitada não foi nem 'sim' e nem 'não'");
        }
        sc.close();
    }
}
