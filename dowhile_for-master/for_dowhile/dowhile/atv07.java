package dowhile_java;

public class atv07 {
    public static void main(String[] args) {
        int cont = 0;
        do {
            if (cont % 2 == 0) {
                System.out.println(cont);
            }
            cont++;
        }while (cont < 20) ;
        System.out.println(cont);
    }
}
