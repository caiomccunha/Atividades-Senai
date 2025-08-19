package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExibicaoNumDigitados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> cincoNumeros = new ArrayList<>();

        System.out.println("Digite itens para adicionar a lista (digite 'sair' para terminar): ");
            while (cincoNumeros.size() < 5){
                String numerosLista = sc.nextLine();
                if (numerosLista.equalsIgnoreCase("sair")){
                    break;
            }
                cincoNumeros.add(numerosLista);
                System.out.println("Item adicionado. Digite outro item (ou 'sair'): ");
                if (cincoNumeros.size() == 5){
                    System.out.println("A lista atingiu o limite de 5 itens.");
                    break;
                }
        }
            sc.close();

        System.out.println("Itens da lista: ");
        for (String item : cincoNumeros){
            System.out.println(item);
        }
    }
}
