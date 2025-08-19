package condicoes;

import java.util.Scanner;

public class atv03_cond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um nome: ");
        String name = sc.nextLine();

        if (name.startsWith("A") || name.startsWith("a")){
            System.out.println("O nome digitado começa com a letra 'A'.");
        }else{
            System.out.println("O nome digitado não começa com a letra 'A'.");
        }
        sc.close();
    }
}
