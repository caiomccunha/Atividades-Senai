package media_notas;

import java.util.Scanner;

public class atv04_media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a primeira nota: ");
        double nota = sc.nextInt();
        System.out.println("Insira a segunda nota: ");
        double nota2 = sc.nextInt();
        double media = (nota + nota2) / 2;

        if (media == 10){
            System.out.println("Nota: " + media + " - " + " Aluno Aprovado com nota máxima");
         }else if (media >= 5 && media < 7){
            System.out.println("Nota: " + media + " - " + " Aluno em Recuperação");
        }else if (media >= 7) {
            System.out.println("Nota : " + media + " - " + " Aluno Aprovado");
        }else{
            System.out.println("Nota : " + media + " - " + " Aluno Reprovado");
        }
        sc.close();
    }
}
