package financas;

import java.util.Scanner;

public class atv05_fin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Valor necessário para o brinde: 500.00 ");
        double brinde = 500;
        System.out.println("Insira o valor gasto pelo cliente: " );
        double valorgasto = sc.nextDouble();
        double valorfaltante = brinde - valorgasto;

        if (valorgasto >= brinde){
            System.out.println("Parabéns, você atingiu o valor necessário para ganhar o brinde da loja");
        }else{
            System.out.println("Compre mais " + valorfaltante + " reais e ganhe um brinde da loja");

    }
}}
