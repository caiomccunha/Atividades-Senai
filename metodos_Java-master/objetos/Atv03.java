package transforming_objects;

import java.util.Scanner;

public class Atv03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a primeira nota: ");
        int nota1 = sc.nextInt();
        System.out.println("Insira a segunda nota: ");
        int nota2 = sc.nextInt();
        System.out.println("Insira a terceira nota: ");
        int nota3 = sc.nextInt();

        double maior = Maior (nota1, nota2, nota3);
        double menor = Menor (nota1, nota2, nota3);
        result(maior, menor);

        sc.close();
    }
    public static double Maior (double a, double b, double c){
        double maior = a;

        if (a >= b && a >= c){
            maior = a;
        } else if (b >= a && b >= c) {
            maior = b;
        }else {
            maior = c;
        }
        return maior;
    }
    public static double Menor (double a, double b, double c){
        double menor = a;

        if (a <= b && a <= c){
            menor = a;
        } else if (b <= a && b <= c) {
            menor = b;
        } {
            menor = c;
        }
        return menor;
    }
    public static void result (double maior, double menor){
        System.out.println("O maior nota é: " + maior);
        System.out.println("O menor nota é: " + menor);
    }
}
