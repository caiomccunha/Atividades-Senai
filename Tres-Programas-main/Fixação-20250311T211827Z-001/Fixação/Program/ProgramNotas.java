package Program;

import Application.Student;

import java.util.Locale;
import java.util.Scanner;

public class ProgramNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Student estudante;
        estudante = new Student();
        System.out.print("Insira o nome do aluno: ");
        estudante.nomeAluno = sc.nextLine();
        System.out.print("Insira a nota do primeiro bimestre: ");
        estudante.nota1 = sc.nextDouble();
        System.out.print("Insira a nota do segundo bimestre: ");
        estudante.nota2 = sc.nextDouble();
        System.out.println("Insira a nota do terceiro bimestre: ");
        estudante.nota3 = sc.nextDouble();

        double finalNote = estudante.notaFinal();
        System.out.println(estudante.nomeAluno);
        System.out.println(estudante.nota1);
        System.out.println(estudante.nota2);
        System.out.println(estudante.nota3);
        System.out.println();
        System.out.printf("Nota Final: %.2f%n" , finalNote);
        estudante.resultadoAluno();


    }
}
