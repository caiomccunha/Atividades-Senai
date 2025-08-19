package dowhile_java;

import java.util.Scanner;

public class atv14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira um valor: ");
        int num = sc.nextInt();
        int cont = 1;
        System.out.println("Os divisores de " + num + " : " );
        do{

            if (num % cont == 0){
                System.out.println(cont);
            }

            cont++;
        }while (cont <= num);

        sc.close();

    }
}
