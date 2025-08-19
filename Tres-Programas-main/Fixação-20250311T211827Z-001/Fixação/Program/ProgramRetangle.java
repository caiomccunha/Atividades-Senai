package Program;

import Application.Retangle;

import java.util.Scanner;

public class ProgramRetangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Retangle a ;
        a = new Retangle();

        System.out.print("Insira a altura de seu retângulo: ");
        a.altura = sc.nextDouble();
        System.out.println();
        System.out.print("Insira a largura de seu retângulo: ");
        a.largura = sc.nextDouble();
        System.out.println();

        double area = a.areaRetangle();
        double perimetroRetang = a.perimetroRetangle();
        double diagonal = a.diagonalRetangle();

        System.out.println("Área: " + area);
        System.out.println("Perimetro: " +perimetroRetang);
        System.out.println("Diagonal: " + diagonal);



    }
}
