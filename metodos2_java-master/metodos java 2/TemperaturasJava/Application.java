package TemperaturasJava;

import java.util.Locale;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira a temperatura em celsius: ");
        double celsius = sc.nextDouble();

        Program programa =  new Program(celsius);

        double escolha = programa.escolha();

        programa.exibirResultados((int) escolha);

        sc.close();
    }
    }

