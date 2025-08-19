package cotidiano;
import java.util.Scanner;
public class atv05_cot {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String user_certo = "Caio";
            int senha_certa = 1234;

            int cont = 3;

            while (cont > 0) {
                System.out.println("Insira um usuário: ");
                String user = sc.nextLine();
                System.out.println("Insira uma senha");
                int senha = sc.nextInt();
                sc.nextLine();  // Limpa o buffer do Scanner

                if (user.equals(user_certo) && senha == senha_certa) {
                    System.out.println("Acesso Concedido !!");
                    break;
                } else {
                    cont--;
                    if (cont > 0) {
                        System.out.println("Usuário ou senha incorretos. Tente Novamente !! Tentativas restantes: " + cont);
                    } else {
                        System.out.println("Número de tentativas excedido. Acesso negado.");
                    }
                }
            }

            sc.close();
        }
    }
