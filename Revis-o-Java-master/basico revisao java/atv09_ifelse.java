import java.util.Scanner;

public class atv09_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira um número: ");
        int num = sc.nextInt();

        if (num >= 10 && num <= 50){
            System.out.println(num + " está no intervalo entre 10 e 50");
        }else{
            System.out.println(num + " está fora do intervalo entre 10 e 50");
        }
        sc.close();
    }
}
