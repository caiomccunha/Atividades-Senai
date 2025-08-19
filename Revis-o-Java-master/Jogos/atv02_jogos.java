package jogos;

import java.util.Scanner;

public class atv02_jogos {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Insira o primeiro valor: ");
        int num1 = sc.nextInt();
        System.out.println("Insira o segundo valor: ");
        int num2 = sc.nextInt();

        if (maiorQueDobro (num1, num2)){
            System.out.println("O primeiro número é maior que o dobro do segundo");
        }else {
            System.out.println("O primeiro número não é maior que o dobro do segundo");
        }
        sc.close();
    }
    private static boolean maiorQueDobro (int num1, int num2){
        return num1 > num2 * 2;
    }
}
