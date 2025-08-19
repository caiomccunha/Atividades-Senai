package Program;

import Application.DadosFuncionarios;
import Application.Retangle;

import java.util.Locale;
import java.util.Scanner;

public class ProgramDados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        DadosFuncionarios dados;

        dados = new DadosFuncionarios();
        System.out.print("Nome: ");
        dados.name = sc.nextLine();
        System.out.println();
        System.out.print("Salário Bruto: ");
        dados.salarioBruto = sc.nextDouble();
        System.out.println();
        System.out.print("Valor Descontado: ");
        dados.impostos = sc.nextDouble();

        double liquido = dados.valorLiquido();
        System.out.printf("Employee: %s , $ %.2f%n" , dados.name, liquido);

        System.out.print("Insira a porcentagem para aumento do salário: ");
        dados.porcentagemAumentoSalario = sc.nextDouble();

        dados.novoSalario();
        System.out.println();
        System.out.printf("Uptade data: %s, $ %.2f%n" , dados.name, dados.novoSalario());



    }
}
