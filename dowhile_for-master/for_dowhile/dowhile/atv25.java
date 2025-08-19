package dowhile_java;

public class atv25 {
    public static void main(String[] args) {
        int base = 5;
        int cont = 1;

        do{
            int num = 1;
            do{
                System.out.print(num + " ");
                num++;
            }while (num <= cont);
            System.out.println();
            cont++;
        }while (cont <= base);
    }
}
