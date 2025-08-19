import java.util.Scanner;

public class atv03_ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

    if (a > b){
        System.out.println(a + " é maior que " + b);
    }else {
        System.out.println(a + " é menor que " + b);
    }
    sc.close();
    }
}
