package media_notas;

import java.util.Scanner;

public class atv03_media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a primeira nota: ");
        int nota = sc.nextInt();
        System.out.println("Insira a segunda nota: ");
        int nota2 = sc.nextInt();
        System.out.println("Insira a terceira nota: ");
        int nota3 = sc.nextInt();

        double maior = nota;
        double menor = nota;

        if (nota > maior){
            maior = nota;
        } else if (nota2 > maior) {
            maior = nota2;
        } else {
            maior = nota3;
        }
        if (nota < menor){
            menor = nota;
        } else if (nota2 < menor) {
            menor = nota2;
        } else {
            menor = nota3;
        }
        System.out.println("A maior nota inserida foi: " + maior + " e a menor nota foi: " + menor);
        sc.close();
    }
}
