package Atv03_MetodomaiorNota;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.print("Insira a segunda nota: ");
        double nota2 = sc.nextDouble();
        System.out.print("Insira a terceira nota: ");
        double nota3 = sc.nextDouble();

        Maiornota maiornota = new Maiornota(nota1, nota2, nota3);
        String resultado = maiornota.toString();
        System.out.println();
        System.out.println(resultado);

    }
}
