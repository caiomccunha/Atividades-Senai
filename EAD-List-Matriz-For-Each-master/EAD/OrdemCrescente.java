package EAD;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class OrdemCrescente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> num = new ArrayList<>();

        System.out.println("Digite 8 números: ");
        for (int i = 0; i < 8; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int numeros = sc.nextInt();
            num.add(numeros);
        }

        Collections.sort(num);

        System.out.println("Lista ordenada: " + num);
    }
}
