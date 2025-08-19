package transforming_objects;

import java.util.Scanner;

public class atv05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira uma idade: ");
        int age = sc.nextInt();

        int kid = crianca(age);
        int young = adolescente(age);
        int adult = adulto(age);
        int old = idoso (age);
        sc.close();
    }

    public static int crianca(int age) {
        if (age >= 0 && age <= 10) {
            System.out.println("Classe de Idade - A");
        }
        return age;
    }
    public static int adolescente (int age){
        if (age >= 11 && age <= 20 ){
            System.out.println("Classe de Idade - B");
        }
        return age;
    }
    public static int adulto (int age){
        if (age >=21 && age <= 30){
            System.out.println("Classe de Idade - C");
        }
        return age;
    }
    public static int idoso (int age){
        if (age > 30){
            System.out.println("Classe de Idade - D");
        }
        return age;
    }
}
