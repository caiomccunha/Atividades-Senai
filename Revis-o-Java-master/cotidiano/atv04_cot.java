package cotidiano;
import java.util.Scanner;
public class atv04_cot {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Insira sua idade: ");
            int idade = sc.nextInt();

            System.out.println("Insira seu peso (em kg): ");
            double peso = sc.nextDouble();

            if (estaAptoParaDoar(idade, peso)) {
                System.out.println("Você está apto para doar sangue.");
            } else {
                System.out.println("Você não está apto para doar sangue.");
            }

            sc.close();
        }

        private static boolean estaAptoParaDoar(int idade, double peso) {
            return idade >= 18 && idade <= 65 && peso >= 50;
        }
    }


