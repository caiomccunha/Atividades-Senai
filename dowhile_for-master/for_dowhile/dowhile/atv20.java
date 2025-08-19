package dowhile_java;

import java.util.Scanner;

public class atv20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int senhacorreta = 12345;
        int senha_digitada;
        do{
            System.out.println("Insira uma senha: ");
            senha_digitada = sc.nextInt();
        }while(senha_digitada != senhacorreta);
        sc.close();
    }
}
