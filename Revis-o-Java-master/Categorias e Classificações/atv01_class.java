package classificações;

import java.util.Scanner;

public class atv01_class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira sua idade: ");
        int age = sc.nextInt();
        
        if (age < 12){
            System.out.println("Criança");
        } else if (age >= 12 && age <18) {
            System.out.println("Adolescente");
        } else if (age >= 18 && age < 60) {
            System.out.println("Adulto");
        }else{
            System.out.println("Idoso");
        }
        sc.close();
    }
}
