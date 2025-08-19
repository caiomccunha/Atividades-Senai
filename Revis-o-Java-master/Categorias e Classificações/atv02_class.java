package classificações;

import java.util.Scanner;

public class atv02_class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira uma idade: ");
        int age = sc.nextInt();
        
        if (age >= 1 && age <=10){
            System.out.println("Classe de Idade - A");
        } else if (age > 10 && age <= 20) {
            System.out.println("Classe de Idade - B");
        } else if (age >= 21 && age <= 30) {
            System.out.println("Classe de Idade - C");
        }
        sc.close();
    }
    }

