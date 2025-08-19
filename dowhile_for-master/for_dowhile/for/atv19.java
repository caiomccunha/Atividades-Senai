package for_comando;

import java.util.Scanner;

public class atv19 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Insira um valor: ");
        int num = sc.nextInt();
        int fatorial = 1;

        for (int cont = 1; cont <= num; cont++){
            fatorial *= cont;
        }
        System.out.println("O fatorial de " + num + " é " + fatorial);
        sc.close();
    }

}
