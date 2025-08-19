package operações;

import java.util.Scanner;

public class atv04_op {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int a,b,c;
        char continuar;
        do{
            System.out.println("Digite o primeiro valor: ");
            a = sc.nextInt();
            System.out.println("Digite o segundo valor: ");
            b =  sc.nextInt();
            System.out.println("Digite o terceiro valor: ");
            c = sc.nextInt();

            formaTriangulo(a,b,c);
            System.out.println("Deseja verificar outros valores? (s/n): ");
            continuar = sc.next().charAt(0);
        }while (continuar == 's' || continuar == 'S');
        sc.close();
    }
    public static void formaTriangulo (int a, int b, int c){
        if ((a + b > c) && (a + c > b) && (b + c > a)){
            System.out.println("Os números podem formar um triângulo");
    }else{
            System.out.println("Os número não podem formar um triângulo");
        }
}}
