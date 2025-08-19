package for_java;

public class atv12 {
    public static void main(String[] args) {
        int cubo = 3;
        for (int cont = 0; cont <= 10; cont++){
            double cube =  Math.pow(cont , cubo);
            System.out.printf("O cubo dos números de 1 até 10 é: %.1f%n", cube);
        }
    }
}
