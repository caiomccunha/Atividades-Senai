import java.util.Scanner;

public class atv10_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner((System.in));
        System.out.println("Insira um número: ");
        int num =  sc.nextInt();

        if (num >= 100 && num <= 200){
            System.out.println(num + " está no intervalo entre 100 e 200");
        }else{
            System.out.println(num + " não está no intervalo entre 100 e 200");
        }
        sc.close();
    }
}
