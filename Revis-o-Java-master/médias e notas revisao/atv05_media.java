package media_notas;

import java.util.Scanner;

public class atv05_media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Média da primeira disciplina;
        System.out.println("Insira as notas da disciplina de Matemática: ");
        System.out.println("Insira a primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.println("Insira a segunda nota: ");
        double nota2 = sc.nextDouble();
        double media = (nota1 + nota2) / 2;
        System.out.println("Nota: " + media);

        //Média da segunda disciplina;

        System.out.println("Insira as notas da disciplina de Português: ");
        System.out.println("Nota 1: ");
        double nota1p = sc.nextDouble();
        System.out.println("Nota 2: ");
        double nota2p = sc.nextDouble();
        double mediaP = (nota1p + nota2p) / 2;
        System.out.println("Nota: " + mediaP);

        if (mediaP >= 7 && media >= 7){
            System.out.println("O aluno foi aprovado nas duas disciplinas");
        } else if (mediaP >= 7 && media < 7 || mediaP < 7 && media >= 7) {
            System.out.println("O aluno foi aprovado em apenas uma disciplina");
        }else{
            System.out.println("O aluno foi reprovado em todas as disciplinas");
        }
        sc.close();

    }
}
