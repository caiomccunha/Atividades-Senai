package for_comando;

public class atv24 {
    public static void main(String[] args) {
        for (int cont = 1; cont <= 10; cont++){
            int numTriangular = (cont * (cont + 1))/2;
            System.out.println("T" + cont + " = " + numTriangular);
        }
    }
}
