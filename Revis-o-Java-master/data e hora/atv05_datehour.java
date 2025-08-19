package horarios;

import java.util.Scanner;

public class atv05_datehour {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o dia: ");
        int dia = scanner.nextInt();

        System.out.println("Digite o mês (1-12): ");
        int mes = scanner.nextInt();

        if (dia > 0 && dia <= 15){
            System.out.println("Esse dia está na primeira quinzena do mês");
        } else if (mes == 2 || mes == 4 || mes == 6 || mes == 10 || mes == 12) {
            System.out.println("Este mês possui um periodo festivo");
        }else{
            System.out.println("Não há nenhuma data especial");
        }
        scanner.close();

    }
    }