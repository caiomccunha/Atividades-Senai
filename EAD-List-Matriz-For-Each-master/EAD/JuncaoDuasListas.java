package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JuncaoDuasListas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> lista1 = new ArrayList<>();
        List <Integer> lista2 = new ArrayList<>();

        //Primeira Lista
        System.out.println("Insira 5 números");
        for (int i = 0; i < 5; i++){
            System.out.print("Número " + (i + 1) + ": ");
            int num = sc.nextInt();
            lista1.add(num);
        }
        //Segunda lista
        System.out.println("Insira 5 números");
        for (int i = 0; i < 5; i++){
            System.out.print("Número " + (i + 1) + ": ");
            int numero = sc.nextInt();
            lista2.add(numero);
        }
        lista1.addAll(lista2);

        System.out.println("Lista Combinada: " + lista1);
    }
}
