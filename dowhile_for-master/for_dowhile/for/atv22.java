package for_comando;

import java.util.Scanner;

public class atv22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira um número: ");
        int num = sc.nextInt();

        System.out.println("Divisores de " + num + " : ");
        for (int cont = 1; cont <= num; cont++){
            if (num % cont == 0){
                System.out.println(cont);
            }
        }
        sc.close();
    }
}
