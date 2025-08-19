package Program;

import Application.bankAccount;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

public class programBankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        bankAccount conta;

        conta = new bankAccount();
        conta.setSaldo();

        int escolha = 0;

        System.out.print("Insira o titular da conta: ");
        String name = sc.nextLine();
        conta.setTitular(name);
        System.out.println("Nome Titular: " + conta.getTitular());
        System.out.println("Saldo: " + conta.getSaldo());
        System.out.println("Qual operação deseja realizar?: ");
        System.out.println("1 - Depósito");
        System.out.println("2 - Saque");
        escolha = sc.nextInt();
        switch (escolha){
            case 1:
                System.out.print("Valor para depósito: ");
                double deposito = sc.nextDouble();
                conta.setDeposito(deposito);
                System.out.println("Depósito Realizado !! Novo Saldo: " + conta.getDeposito());
                break;
            case 2:
                System.out.print("Valor para saque: ");
                double saque =  sc.nextDouble();
                conta.setSaque(saque);
                conta.getSaque();
                break;
            default:
                System.out.println("Opção Inválida. Saindo do programa");
        }






    }
}
