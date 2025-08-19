package EAD;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class NumerosParesForEach {
    public static void main(String[] args) {
        List <Integer> numeros = new ArrayList<>();
        Random num = new Random();
        int par = 0;
        for (int i = 0; i < 10; i++){
            int number = num.nextInt(100);
            if (number % 2 == 0){
                numeros.add(number);
            }
        }
        for (int pares : numeros){
            System.out.println("Os números pares da lista são: " + pares);
        }

    }
}
