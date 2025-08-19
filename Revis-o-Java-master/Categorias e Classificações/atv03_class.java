package classificações;

import java.util.Scanner;

public class atv03_class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double altura;
        System.out.println("Escolha o sexo para continuar: 'F/f' ou 'M/m'");
        char sexo = sc.next().charAt(0);

        switch (sexo) {
            case 'M':
            case 'm':
                System.out.println("Insira uma altura: ");
                altura = sc.nextDouble();
                if (altura < 1.65) {
                    System.out.println("É um homem baixo");
                } else if (altura >= 1.65 && altura <= 1.80) {
                    System.out.println("É um homem médio");
                } else {
                    System.out.println("É um homem alto");
                }
                break;

            case 'F':
            case 'f':
                System.out.println("Insira uma altura: ");
                altura = sc.nextDouble();
                if (altura < 1.50) {
                    System.out.println("É uma mulher baixa");
                } else if (altura >= 1.50 && altura <= 1.65) {
                    System.out.println("É uma mulher média");
                } else {
                    System.out.println("É uma mulher alta");
                }
                break;

            default:
                System.out.println("Escolha inválida. Por favor, escolha 'F/f' ou 'M/m'.");
                break;
        }

        sc.close();
    }
}
