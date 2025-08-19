package transforming_objects;

import java.util.Scanner;

public class Atv04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a temperatura em celsuis: ");
        double celsius = sc.nextDouble();
        int escolha;
        do {
            System.out.println("Escolha para qual escala deseja converter a temperatura: ");
            System.out.println("1 - Fahrenheit");
            System.out.println("2 - Kelvin");

            escolha = sc.nextInt();
        }while (escolha != 1 && escolha != 2);
        double fahren = celsiusparafahrenheit(escolha, celsius);
        double Kelvin = celsiusparakelvin(escolha, celsius);
        resultado(fahren, Kelvin, escolha);

        sc.close();
    }

    public static double celsiusparafahrenheit(double escolha, double celsius) {
        double fahrenheit = 0;
        if (escolha == 1) {
            fahrenheit = (celsius * 9 / 5) + 32;
        }
        return fahrenheit;
    }

    public static double celsiusparakelvin(double escolha, double celsius) {
        double kelvin = 0;
        if (escolha == 2) {
            kelvin = celsius + 273.15;
        }
        return kelvin;
    }

    public static void resultado(double fahrenheit, double kelvin, double escolha) {
        if (escolha == 1) {
            System.out.println("Temperatura em fahrenheit: " + fahrenheit);
        } else if (escolha == 2) {
            System.out.println("Temperatura em Kelvin: " + kelvin);
        } else {
            System.out.println("Insira um valor válido");
        }

    }
}
