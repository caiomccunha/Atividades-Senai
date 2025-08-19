package transforming_objects;

import java.util.Scanner;

public class atv01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a primeira nota: ");
        int nota1 = sc.nextInt();
        System.out.print("Insira a segunda a nota: ");
        int nota2 = sc.nextInt();
        double result = media (nota1 , nota2);
        resultado(result);
        sc.close();
    }

    public static double media(int nota1, int nota2) {
        double media = (double)(nota1 + nota2) / 2;
        return media;
    }
    public static void resultado (double media){
        System.out.println(media);
    }


}



