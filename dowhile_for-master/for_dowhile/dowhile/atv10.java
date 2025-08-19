package dowhile_java;

import java.util.Scanner;

public class atv10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0;
        int num;

        do{
            System.out.println("Digite um número: ");
            num = sc.nextInt();
            if (num != 0){
                cont++;
            }
        }while (num !=0);
        System.out.printf("Foram digitados %d números antes do 0", cont);
        sc.close();
    }
}
