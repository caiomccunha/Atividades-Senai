package condicoes;

import java.util.Scanner;

public class atv04_cond {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Digite um nome: ");
        String word = sc.nextLine();

        if (word.length() >= 5){
            System.out.println("A palavra inserida possui 5 ou mais caracteres");
        }else{
            System.out.println("A palavra inserida possui menos que 5 caracteres");
        }
        sc.close();
    }
}
