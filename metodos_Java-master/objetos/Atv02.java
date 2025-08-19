package transforming_objects;

import java.util.Scanner;

public class Atv02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o salário mensal: ");
        double salarioMensal = sc.nextDouble();
        double limite = limiteParcelas(salarioMensal);
        double result;
        double produto = Produto();
        double numParc = numeroParcelas();
        double parcelas = Parcelas(produto, numParc);
        resultado(limite, parcelas, numParc);
        sc.close();
    }
    public static double Produto (){
        Scanner produto = new Scanner(System.in);
        System.out.println("Insira o valor do produto: ");
        double valorProd = produto.nextDouble();
        return valorProd;
    }
    public static double numeroParcelas(){
        Scanner numParcelas = new Scanner(System.in);
        System.out.println("Insira o número de vezes que deseja parcelar a ");
        double num = numParcelas.nextDouble();
        return num;
    }
    public static double Parcelas (double valorProd, double numParcelas){
        Scanner parcela = new Scanner(System.in);
        double valorParcelas = valorProd / numParcelas;
        return  valorParcelas;
    }

    public static double limiteParcelas (double salarioMensal){
        double limite = salarioMensal * 0.10;
        return limite;
    }
    public static void resultado (double limite , double valorParcela,double numParcelas){
        if (valorParcela <= limite){
            System.out.println("A compra pode ser feita em " + numParcelas + " parcelas");
        }else {
            System.out.println("A compra não pode ser feita, pois as parcelas excedem o limite");
        }
    }

}
