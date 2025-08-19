package decisões_finaceiras;

import java.util.Scanner;

public class atv01_fin {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Insira um valor em uma conta: ");
        double valor_banco = sc.nextDouble();

        if (valor_banco < 5) {
            System.out.println("Não é possível realizar o saque !! Saldo insulficiente");
        }else{
            System.out.println("Escolha o valor que deseja sacar");
        }
        sc.close();
    }
}
