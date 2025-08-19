import java.util.Scanner;

public class atv06_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira um ano: ");
        int ano = sc.nextInt();

        if (ano % 4 == 0 || ano % 100 == 0 && ano % 400 == 0) {
            System.out.println(ano + " é bissexto");
        }else{
            System.out.println(ano + " não é bissexto");
        }
        sc.close();
    }
}
