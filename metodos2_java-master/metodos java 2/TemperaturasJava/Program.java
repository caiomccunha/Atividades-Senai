package TemperaturasJava;

import java.util.Scanner;

public class Program {
        public double temperaturaCelsius;
        public double temperaturaFahrenheit;
        public double temperaturaKelvin;

        public Program (double temperaturaCelsius){
            this.temperaturaCelsius = temperaturaCelsius;
        }

        public double escolha (){
            Scanner sc = new Scanner(System.in);
            int escolha = 0;
            do{
                System.out.println("Escolha qual escala de temperatura deseja realizar a temperatura: ");;
                System.out.println("1 - Fahrenheit");
                System.out.println("2 - Kelvin");
                escolha = sc.nextInt();
            }while (escolha != 1 && escolha != 2);
            return escolha;
        }
        public double celsiusFahrenheit (){
            return (temperaturaCelsius * 9 / 5) + 32;
        }
        public double celsiusKelvin (){
            return temperaturaCelsius + 273.15;
        }

        public void exibirResultados(int escolha){
            if (escolha == 1){
                temperaturaFahrenheit = celsiusFahrenheit();
                System.out.println("Temperatura em Fahrenheit: " + temperaturaFahrenheit);
            } else if (escolha == 2) {
                temperaturaKelvin = celsiusKelvin();
                System.out.println("Temperatura em Kelvin: " + temperaturaKelvin);
            }

        }
}
