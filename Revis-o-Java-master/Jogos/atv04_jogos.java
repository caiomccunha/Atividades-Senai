package jogos;

import java.util.Scanner;

public class atv04_jogos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o primeiro valor: ");
        int num1 = sc.nextInt();
        System.out.println("Insira o segundo valor: ");
        int num2 = sc.nextInt();
        System.out.println("Insira o terceiro valor: ");
        int num3 = sc.nextInt();
        int maior = 0;
        int medio = 0;
        int menor = 0;

        if (num1 > num2 && num1 > num3 && num2 > num3){
            maior = num1;
            medio = num2;
            menor = num3;
            System.out.println(maior + " , " + medio+ " , " + menor);
        } else if (num2 > num1 && num2 > num3 && num1 > num3) {
            maior = num2;
            medio = num1;
            menor = num3;
            System.out.println(maior + " , " + medio + " , " + menor);
        }else if (num3 > num1 && num3 > num2 && num2 > num1) {
            maior = num3;
            medio = num2;
            menor = num1;
            System.out.println(maior + " , " + medio + " , " + menor);
    }else if (num3 > num1 && num3 > num2 && num1 > num2) {
        maior = num3;
        medio = num1;
        menor = num2;
        System.out.println(maior + " , " + medio + " , " + menor);
        sc.close();
}}}
