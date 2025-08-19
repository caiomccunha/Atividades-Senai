package decisões_finaceiras;

import java.util.Scanner;

public class atv03_fin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Salário: ");
        double salario = sc.nextDouble();

        if (salario > 3000){
            System.out.println("Financiamento liberado");
        }else{
            System.out.println("Financiamento negado");
        }
        sc.close();
    }
}
