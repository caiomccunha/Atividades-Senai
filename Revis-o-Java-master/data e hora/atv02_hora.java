package horarios;

import java.util.Scanner;

public class atv02_hora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira um mês: ");
        int mouth =  sc.nextInt();

        if (mouth > 0 && mouth <= 12){
            System.out.println("Mês válido");
        }else{
            System.out.println("Mês inválido");
        }
        sc.close();
}}
