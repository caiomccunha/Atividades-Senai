package for_java;

public class atv13 {
    public static void main(String[] args) {
        int num = 10;
        int a = 0, b = 1;

        for (int i = 0; i <= num; i++){
            System.out.print(a + " ");
            int temp = a;
            a = b;
            b = temp + b;
            System.out.println("Os 10 primeiros núemros da sequência fibonacci são: " + b);
        }
    }
}
