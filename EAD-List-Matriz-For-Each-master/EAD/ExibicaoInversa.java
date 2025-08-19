package EAD;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ExibicaoInversa {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            List<Integer> num = new ArrayList<>();

            System.out.println("Digite 7 números: ");
            for (int i = 0; i < 7; i++){
                System.out.print("Número " + (i + 1) + ": ");
                int numeros = sc.nextInt();
                num.add(numeros);
            }
        Collections.reverse(num);

        System.out.println("Lista invertida: " + num);
    }
}
