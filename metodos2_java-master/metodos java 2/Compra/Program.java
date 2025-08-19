package metodos.Atv02;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o salário mensal: ");
        double salarioMensal = sc.nextDouble();

        Compra compra = new Compra(salarioMensal);

        double produto = compra.Produto(sc);

        double numParcelas = compra.numeroParcelas(sc);

        double parcelas = compra.Parcelas(produto, numParcelas);

        String result = compra.toString();

        compra.resultado(result);
    }
}
