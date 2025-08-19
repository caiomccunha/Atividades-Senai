package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExibicaoNumUsandoForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> number = new ArrayList<>();
        System.out.println("Digite 5 números");

        for (int i = 0; i < 5; i++){
            System.out.println("Número " + (i + 1) + ": ");
            int num = sc.nextInt();
            number.add(num);
        }
        System.out.println("Você digitou: ");
        for (int num :  number){
            System.out.println(num);
        }
        sc.close();
    }
}
