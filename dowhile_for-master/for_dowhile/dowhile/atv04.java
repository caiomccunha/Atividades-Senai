package dowhile_java;

public class atv04 {
    public static void main(String[] args) {
        int num = 10;
        int cont = 1;

        do{
            cont = num --;
            System.out.println(cont);
        }while (cont > 1 && cont <= 10);
    }
}
