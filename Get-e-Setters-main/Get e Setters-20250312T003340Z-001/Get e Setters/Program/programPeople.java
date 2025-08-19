package Program;

import Application.people;

import java.util.Locale;
import java.util.Scanner;

public class programPeople {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        people pessoas;

        pessoas = new people();
        System.out.print("Digite um nome: ");
        String nome = sc.nextLine();
        pessoas.setName(nome);
        System.out.print("Insira uma idade: ");
        int idade = sc.nextInt();
        pessoas.setAge(idade);

        System.out.printf("Nome: %s ; Idade: %d anos" , pessoas.getName(), pessoas.getAge());
        sc.close();
    }
}
