package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MultiplicadorForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> num = new ArrayList<>();

        for (int i = 0; i < 5; i++){
            System.out.println("Insira " + (5 - i) + " números: ");
            int numero = sc.nextInt();
            num.add(numero);
        }

        System.out.println("Insira um valor para multiplicar: ");
        int multiplicador = sc.nextInt();

        List<Integer> multipliedNumbers = new ArrayList<>();
        for (int number : num){
            multipliedNumbers.add(number * multiplicador);
        }
        System.out.println("A lista resultante é: " + multipliedNumbers);
    }
}
