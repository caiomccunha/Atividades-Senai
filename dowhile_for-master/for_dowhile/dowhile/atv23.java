package dowhile_java;

public class atv23 {
    public static void main(String[] args) {
        int cont = 1;
        int numTriang;
        do{
            numTriang = (cont * (cont + 1)) / 2;
            System.out.printf("T%d = %d%n", cont, numTriang);
            cont++;
        }while (cont <= 10);
    }
}
