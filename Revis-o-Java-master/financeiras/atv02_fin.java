package decisões_finaceiras;

import java.util.Scanner;

public class atv02_fin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o valor de um produto: ");
        double valor = sc.nextDouble();
        double desconto;
        double valor_final;
        if(valor < 500){
          desconto = 0;
          valor_final = valor - desconto;
            System.out.println("O valor de desconto é: " + desconto + " reais");
            System.out.println("O valor final será: " + valor);
        } else if (valor >= 500) {
            desconto = valor * 10 / 100;
            valor_final = valor - desconto;
            System.out.println("O valor de desconto é: " + desconto + " reais");
            System.out.println("O valor final será: " + valor_final);
        }
        sc.close();
    }
}
