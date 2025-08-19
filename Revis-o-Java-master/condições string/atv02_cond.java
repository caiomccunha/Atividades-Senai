package condicoes;

import java.util.Scanner;

public class atv02_cond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira uma senha: ");
        String senha = sc.nextLine();
        String senha_correta = "12345";
        int i = 3;

        while (i > 0) {
            if (senha_correta.equals(senha)) {
                System.out.println("Senha correta!! Acesso Liberado");
                break;
            } else {
                i--;
                if (i > 0) {
                    System.out.println("Senha incorreta !! " + i + " tentativas restantes");
                    System.out.println("Insira a senha: ");
                    senha = sc.nextLine();
                } else {
                    System.out.println("Acesso Bloqueado");
                }
            }
        }
        sc.close();
    }
}
