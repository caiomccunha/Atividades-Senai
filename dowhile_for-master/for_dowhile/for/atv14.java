package for_java;

public class atv14 {
    public static void main(String[] args) {
        for (int i = 2; i <= 50; i++){
            boolean ePrimo = true;

        for (int cont = 2; cont <= Math.sqrt(i); cont++){
            if (i % cont == 0){
                ePrimo = false;
                break;
            }
        }
            if (ePrimo){
                System.out.println("Os números primos entre 1 e 50 são: " + i );
            }
        }
    }
}
