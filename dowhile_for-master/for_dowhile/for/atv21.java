package for_comando;

import java.util.Scanner;

public class atv21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira um número: ");
        String numdig = sc.nextLine();
        int soma = 0;

        for (int cont = 0; cont < numdig.length(); cont++){
            char c = numdig.charAt(cont);
            soma +=Character.getNumericValue(c);
        }
        System.out.println("A soma dos dígitos é: " + soma);
        sc.close();
    }
}
