import java.util.Scanner;

public class atv07_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira um valor: ");
        int num = sc.nextInt();

        if (num % 5 == 0){
            System.out.println(num + " é múltiplo de 5");
        }else{
            System.out.println(num + " não é múltiplo de 5");
        }
        sc.close();
    }
}
