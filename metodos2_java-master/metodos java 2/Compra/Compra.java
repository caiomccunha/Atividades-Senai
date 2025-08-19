package metodos.Atv02;

import javax.swing.*;
import java.util.Scanner;

public class Compra {
    public double salarioMensal;
    public double limite;
    public double valorProduto;
    public double numeroParcelas;
    public double valorParcela;

    public Compra (double salarioMensal){
        this.salarioMensal = salarioMensal;
        this.limite = limiteParcelas();
    }
    public double Produto (Scanner sc){
        System.out.print("Insira o valor do produto: ");
        this.valorProduto = sc.nextDouble();
        return valorProduto;
    }
    public double numeroParcelas (Scanner sc){
        System.out.print("Insira o número de parcelas: ");
        this.numeroParcelas = sc.nextDouble();
        return numeroParcelas;
    }
    public double Parcelas (double valorProduto, double numeroParcelas){
        this.valorParcela = valorProduto /numeroParcelas;
        return valorParcela;
    }
    public double limiteParcelas(){
        return this.salarioMensal * 0.10;
    }

    public void resultado (double valorParcela, double numParcelas){
        if (valorParcela <= limite){
            System.out.println("A compra pode ser feita em " + (int) numParcelas + " parcelas de R$ " + valorParcela);
        }else {
            System.out.println("A compra não pode ser feita, pois as parcelas excedem o limite de 10% do salário");

        }
    }

    @Override
    public String toString() {
        return "Salário Mensal: R$ " +
                salarioMensal + "\n" +
                "Limite para parcelas (10%): R$ " +
                limite + "\n" +
                "Valor do Produto: R$ " +
                valorProduto + "\n" +
                "Número de Parcelas: " +
                (int) numeroParcelas + "\n" +
                "Valor de cada parcelas: R$ " +
                valorParcela;
    }

    public void resultado(String result) {
        String resultado = toString();
        System.out.println(resultado);
    }
}
