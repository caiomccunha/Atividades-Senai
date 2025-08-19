package dowhile_java;

import java.util.Scanner;

public class atv13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira um valor: ");
        String num = sc.nextLine();
        int soma = 0;
        int cont = 0;

        do {
            char c = num.charAt(cont);
            soma += Character.getNumericValue(c);
            cont ++;
        }while (cont < num.length());
        System.out.printf("A soma dos digitos é: %d", soma);
        sc.close();
    }
}
