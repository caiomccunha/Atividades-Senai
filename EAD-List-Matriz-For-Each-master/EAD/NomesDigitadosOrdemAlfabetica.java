package EAD;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class NomesDigitadosOrdemAlfabetica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List <String> nomes = new ArrayList<>();

        System.out.println("Insira 5 nomes");
        for (int i = 0; i < 5; i++){
            System.out.println("Nome " + (i + 1) + ": ");
            String name = sc.nextLine();
            nomes.add(name);
        }
        Collections.sort(nomes);

        for (String nome : nomes){
            System.out.println(nome);
        }
    }
}
