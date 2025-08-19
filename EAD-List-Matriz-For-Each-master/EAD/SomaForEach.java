package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SomaForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> number = new ArrayList<>();

        int soma = 0;
        System.out.println("Insira os elementos: ");
        for (int i = 0; i < 5;i++){
            int num = sc.nextInt();
            number.add(num);
        }
        for (int num : number){
            soma += num;
        }
        System.out.printf("A soma de todos os elementos é: %d" , soma);

    }
}
