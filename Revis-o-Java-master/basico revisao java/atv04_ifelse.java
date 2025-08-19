import java.util.Scanner;

public class atv04_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira sua idade: ");
        int idade = sc.nextInt();

        if (idade > 16){
            System.out.println("Você está apto à votar");
        }else{
            System.out.println("Você não está apto à votar");
        }
    sc.close();
    }
}
