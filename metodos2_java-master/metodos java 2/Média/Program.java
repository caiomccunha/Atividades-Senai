package metodos.Atv01;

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

        Media media = new Media(nota1, nota2);
        String result = media.toString();
        System.out.println();
        System.out.println(result);

    }
}
