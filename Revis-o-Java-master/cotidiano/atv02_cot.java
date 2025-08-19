package cotidiano;
import java.util.Scanner;

public class atv02_cot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int CODIGO_ACESSO = 1234; // Definindo o código de acesso

        System.out.println("Insira o código de acesso: ");
        int codigoInserido = sc.nextInt();

        if (verificaCodigo(codigoInserido, CODIGO_ACESSO)) {
            System.out.println("Acesso concedido.");
        } else {
            System.out.println("Acesso negado. Código de acesso incorreto.");
        }

        sc.close();
    }

    private static boolean verificaCodigo(int codigoInserido, int codigoAcesso) {
        return codigoInserido == codigoAcesso;
    }
}

