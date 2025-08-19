package cotidiano;
import java.util.Scanner;
public class atv03_ct {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Insira a temperatura em graus Celsius: ");
            double celsius = sc.nextDouble();

            System.out.println("Escolha a conversão desejada:");
            System.out.println("1. Para Fahrenheit");
            System.out.println("2. Para Kelvin");
            int escolha = sc.nextInt();

            if (escolha == 1) {
                double fahrenheit = celsiusParaFahrenheit(celsius);
                System.out.printf("A temperatura em Fahrenheit é: %.2f%n", fahrenheit);
            } else if (escolha == 2) {
                double kelvin = celsiusParaKelvin(celsius);
                System.out.printf("A temperatura em Kelvin é: %.2f%n", kelvin);
            } else {
                System.out.println("Escolha inválida.");
            }

            sc.close();
        }

        public static double celsiusParaFahrenheit(double celsius) {
            return (celsius * 9 / 5) + 32;
        }

        public static double celsiusParaKelvin(double celsius) {
            return celsius + 273.15;
        }
    }


