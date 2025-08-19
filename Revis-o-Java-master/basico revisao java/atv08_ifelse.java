import java.util.Scanner;

public class atv08_ifelse {
        public static void main(String[] args) {
            Scanner sc  = new Scanner(System.in);
            System.out.print("Digite um caractere: ");
            char caractere = sc.next().charAt(0);

            if (isVogal(caractere)) {
                System.out.println("O caractere " + caractere + " é uma vogal.");
            } else {
                System.out.println("O caractere " + caractere + " não é uma vogal.");
            }
            sc.close();
        }


        public static boolean isVogal(char caractere) {
            caractere = Character.toLowerCase(caractere);
            return caractere == 'a' || caractere == 'e' || caractere == 'i' || caractere == 'o' || caractere == 'u';
        }

    }

