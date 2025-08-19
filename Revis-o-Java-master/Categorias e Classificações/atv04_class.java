package classificações;

import java.util.Scanner;

public class atv04_class {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Digite a pressão sistólica (PS): ");
        int ps = sc.nextInt();

        System.out.print("Digite a pressão diastólica (PD): ");
        int pd = sc.nextInt();

        verificarNivelDeRisco(ps, pd);

        sc.close();
    }

    public static void verificarNivelDeRisco(int ps, int pd) {
        if (ps < 120 && pd < 80) {
            System.out.println("Nível de risco: Normal");
        } else if ((ps >= 120 && ps <= 139) || (pd >= 80 && pd <= 89)) {
            System.out.println("Nível de risco: Moderado");
        } else if (ps >= 140 || pd >= 90) {
            System.out.println("Nível de risco: Alto");
        } else {
            System.out.println("Valores de pressão arterial inválidos.");
        }
    }
}

