package cotidiano;

import java.util.Scanner;

public class atv01_cot {
    public class Pedagio {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Digite o número da placa do veículo (sem letras): ");
            String placa = sc.nextLine();

            if (placaPermitida(placa)) {
                System.out.println("O veículo pode passar pelo pedágio.");
            } else {
                System.out.println("O veículo não pode passar pelo pedágio.");
            }

            sc.close();
        }

        private static boolean placaPermitida(String placa) {
            char ultimoDigito = placa.charAt(placa.length() - 1);
            int digito = Character.getNumericValue(ultimoDigito);
            return digito % 2 == 0;
        }}}