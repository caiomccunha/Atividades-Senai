package TipoIdade;

import java.util.Locale;
import java.util.Scanner;

public class TelaInicial {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira sua idade: ");
        int age = sc.nextInt();

        Program programa = new Program(age);
        programa.mensagem = programa.kid(age , programa.mensagem);
        programa.mensagem = programa.young(age , programa.mensagem);
        programa.mensagem = programa.adult(age , programa.mensagem);
        programa.mensagem = programa.old(age , programa.mensagem);
        String result = programa.mensagem;
        System.out.println(result);
    }
}
