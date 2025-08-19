package media_notas;

import java.util.Scanner;

public class atv01_media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a primeira nota: ");
        int nota = sc.nextInt();
        System.out.println("Insira a segunda nota: ");
        int nota2 = sc.nextInt();
        int media = (nota + nota2) / 2;

        if (media >= 7){
            System.out.println(media + " : " + "Aluno Aprovado");
        }else{
            System.out.println(media + " : " + "Aluno Reprovado");
        }
        sc.close();
    }
}
