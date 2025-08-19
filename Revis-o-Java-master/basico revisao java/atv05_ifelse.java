import java.util.Scanner;

public class atv05_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o primeiro valor: " );
        int a = sc.nextInt();
        System.out.println("Insira o segundo valor: ");
        int b = sc.nextInt();
        System.out.println("Insira o terceiro valor: ");
        int c = sc.nextInt();

        if (a > b & a > b){
            System.out.println(a + " é o maior valor inserido");
        }else if (b > a & b > c){
            System.out.println(b + " é o maior valor inserido");
        }else{
            System.out.println(c +  " é o maior valor inserido");
        }
        sc.close();
    }
}
