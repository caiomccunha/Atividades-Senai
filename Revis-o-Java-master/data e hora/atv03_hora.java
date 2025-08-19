package horarios;

import java.util.Scanner;

public class atv03_hora {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Digite o dia: ");
            int dia = scanner.nextInt();

            System.out.println("Digite o mês (1-12): ");
            int mes = scanner.nextInt();

            System.out.println("Digite o ano: ");
            int ano = scanner.nextInt();

            boolean dataValida = dia > 0 && dia <= diasNoMes(mes, ano);

            if (dataValida) {
                System.out.println("A data é válida.");
            } else {
                System.out.println("A data é inválida.");
            }

            scanner.close();
        }

        private static int diasNoMes(int mes, int ano) {
            return switch (mes) {
                case 2 -> (anoBissexto(ano) ? 29 : 28);
                case 4, 6, 9, 11 -> 30;
                default -> 31;
            };
        }

        private static boolean anoBissexto(int ano) {
            return (ano % 4 == 0) && (ano % 100 != 0 || ano % 400 == 0);
        }
    }

